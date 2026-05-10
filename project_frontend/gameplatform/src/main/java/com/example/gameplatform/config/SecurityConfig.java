package com.example.gameplatform.config;

import com.example.gameplatform.security.JwtFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

/**
 * SecurityConfig est la classe responsable de la configuration
 * de la sécurité de l'application.
 *
 * Elle permet de définir :
 * - les routes publiques
 * - les routes protégées
 * - les autorisations selon le rôle de l'utilisateur
 * - la configuration JWT
 * - la configuration CORS
 * - la gestion des sessions
 *
 * Dans ce projet, l'authentification est basée sur JWT.
 * Cela signifie que le serveur ne garde pas de session utilisateur.
 * Chaque requête protégée doit contenir un token JWT valide.
 */
@EnableMethodSecurity
@Configuration
public class SecurityConfig {

    /**
     * Filtre JWT utilisé pour intercepter les requêtes HTTP.
     *
     * Ce filtre vérifie si la requête contient un token JWT valide.
     * Si le token est valide, l'utilisateur est authentifié dans Spring Security.
     */
    private final JwtFilter jwtFilter;

    /**
     * Constructeur permettant d'injecter le filtre JWT.
     *
     * L'injection par constructeur est recommandée car elle rend
     * le code plus clair, plus testable et plus maintenable.
     *
     * @param jwtFilter filtre responsable de la vérification du token JWT
     */
    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    /**
     * Bean principal de configuration de la sécurité.
     *
     * SecurityFilterChain permet de définir les règles de sécurité appliquées
     * aux requêtes HTTP de l'application.
     *
     * @param http objet utilisé pour configurer la sécurité HTTP
     * @return la chaîne de filtres de sécurité construite
     * @throws Exception en cas d'erreur de configuration
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                /*
                 * Désactivation de CSRF.
                 *
                 * CSRF est utile pour les applications web utilisant des sessions.
                 * Ici, nous utilisons JWT avec une architecture stateless,
                 * donc CSRF peut être désactivé.
                 */
                .csrf(csrf -> csrf.disable())

                /*
                 * Activation et configuration de CORS.
                 *
                 * Cela permet au frontend React lancé sur http://localhost:3000
                 * de communiquer avec le backend Spring Boot.
                 */
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))

                /*
                 * Désactivation de la protection frameOptions.
                 *
                 * Cette configuration est importante pour permettre l'affichage
                 * de la console H2 dans un navigateur.
                 */
                .headers(headers -> headers.frameOptions(HeadersConfigurer.FrameOptionsConfig::disable))

                /*
                 * Désactivation du formulaire de connexion par défaut de Spring Security.
                 *
                 * Nous n'utilisons pas la page de login générée par Spring,
                 * car l'authentification se fait via une API REST et un token JWT.
                 */
                .formLogin(form -> form.disable())

                /*
                 * Désactivation de l'authentification Basic.
                 *
                 * L'application n'utilise pas username/password dans l'en-tête Basic Auth,
                 * mais un token JWT envoyé dans les requêtes.
                 */
                .httpBasic(basic -> basic.disable())

                /*
                 * Configuration de la gestion des sessions.
                 *
                 * SessionCreationPolicy.STATELESS signifie que Spring Security
                 * ne crée pas et n'utilise pas de session côté serveur.
                 *
                 * Chaque requête doit donc être authentifiée par un token JWT.
                 */
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                /*
                 * Définition des règles d'autorisation.
                 *
                 * Cette partie indique quelles routes sont publiques,
                 * quelles routes nécessitent une connexion,
                 * et quelles routes nécessitent le rôle ADMIN.
                 */
                .authorizeHttpRequests(auth -> auth

                        /*
                         * Routes d'authentification publiques.
                         *
                         * Ces routes doivent être accessibles sans token JWT,
                         * car elles permettent à l'utilisateur de s'inscrire,
                         * de se connecter et de vérifier son email.
                         */
                        .requestMatchers("/api/auth/**").permitAll()

                        /*
                         * Autorisation d'accès à la console H2.
                         *
                         * Cette console est utilisée pendant le développement
                         * pour consulter la base de données H2.
                         */
                        .requestMatchers("/h2-console/**").permitAll()

                        /*
                         * Autorisation des requêtes OPTIONS.
                         *
                         * Les requêtes OPTIONS sont souvent envoyées automatiquement
                         * par le navigateur avant certaines requêtes HTTP.
                         * Elles sont nécessaires pour éviter les problèmes CORS.
                         */
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                        /*
                         * Les requêtes GET sur les jeux sont publiques.
                         *
                         * Cela permet à tous les utilisateurs, même non connectés,
                         * de consulter la liste des jeux et les détails d'un jeu.
                         */
                        .requestMatchers(HttpMethod.GET, "/api/games").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/games/**").permitAll()

                        /*
                         * Les opérations de création, modification et suppression
                         * des jeux sont réservées aux administrateurs.
                         *
                         * Seul un utilisateur ayant le rôle ADMIN peut ajouter,
                         * modifier ou supprimer un jeu.
                         */
                        .requestMatchers(HttpMethod.POST, "/api/games").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/games/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/games/**").hasRole("ADMIN")

                        /*
                         * Sauvegarde d'un score.
                         *
                         * Cette route nécessite une authentification.
                         * Un utilisateur connecté peut enregistrer son score.
                         */
                        .requestMatchers(HttpMethod.POST, "/api/scores").authenticated()

                        /*
                         * Consultation des scores personnels.
                         *
                         * Cette route est accessible uniquement aux utilisateurs connectés.
                         */
                        .requestMatchers(HttpMethod.GET, "/api/scores/me").authenticated()

                        /*
                         * Consultation du leaderboard.
                         *
                         * Cette route est publique afin que tous les visiteurs
                         * puissent voir le classement d'un jeu.
                         */
                        .requestMatchers(HttpMethod.GET, "/api/scores/leaderboard/**").permitAll()

                        /*
                         * Toutes les autres requêtes nécessitent une authentification.
                         */
                        .anyRequest().authenticated()
                )

                /*
                 * Ajout du filtre JWT dans la chaîne de sécurité.
                 *
                 * Le filtre JWT est exécuté avant UsernamePasswordAuthenticationFilter.
                 * Cela permet de vérifier le token JWT avant que Spring Security
                 * ne traite l'authentification classique.
                 */
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    /**
     * Configuration CORS de l'application.
     *
     * CORS permet à une application frontend lancée sur un autre domaine
     * ou un autre port de communiquer avec le backend.
     *
     * Dans ce projet, le frontend React fonctionne sur http://localhost:3000,
     * tandis que le backend Spring Boot fonctionne souvent sur http://localhost:8080.
     *
     * @return une source de configuration CORS utilisée par Spring Security
     */
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();

        /*
         * Définition de l'origine autorisée.
         *
         * Seul le frontend lancé sur http://localhost:3000
         * est autorisé à envoyer des requêtes vers ce backend.
         */
        configuration.setAllowedOrigins(List.of("http://localhost:3000"));

        /*
         * Définition des méthodes HTTP autorisées.
         *
         * GET    : lire des données
         * POST   : créer des données
         * PUT    : modifier des données
         * DELETE : supprimer des données
         * OPTIONS: gérer les requêtes préliminaires CORS
         */
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));

        /*
         * Autorise tous les headers dans les requêtes.
         *
         * Cela permet notamment d'envoyer le header Authorization
         * contenant le token JWT.
         */
        configuration.setAllowedHeaders(List.of("*"));

        /*
         * Autorise l'envoi des informations d'identification.
         *
         * Cette option peut être utile si le frontend envoie des cookies,
         * des headers d'autorisation ou d'autres informations sécurisées.
         */
        configuration.setAllowCredentials(true);

        /*
         * Enregistrement de la configuration CORS pour toutes les routes.
         */
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);

        return source;
    }
}