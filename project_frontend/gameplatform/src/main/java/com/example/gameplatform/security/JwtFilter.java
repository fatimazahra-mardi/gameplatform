package com.example.gameplatform.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

/**
 * JwtFilter est un filtre de sécurité utilisé pour vérifier le token JWT
 * envoyé dans les requêtes HTTP.
 *
 * Cette classe hérite de OncePerRequestFilter, ce qui signifie que le filtre
 * est exécuté une seule fois pour chaque requête.
 *
 * Son rôle principal est de :
 * - récupérer le token JWT depuis le header Authorization
 * - vérifier si le token est valide
 * - extraire l'email et le rôle de l'utilisateur
 * - authentifier l'utilisateur dans le contexte de Spring Security
 *
 * Si le token est absent ou invalide, le filtre ne bloque pas directement
 * la requête. C'est SecurityConfig qui décide ensuite si la route demandée
 * nécessite une authentification ou non.
 */
@Component
public class JwtFilter extends OncePerRequestFilter {

    /**
     * Service utilisé pour manipuler les tokens JWT.
     *
     * Il permet d'extraire les informations contenues dans le token,
     * comme l'email et le rôle de l'utilisateur.
     */
    private final JwtService jwtService;

    /**
     * Constructeur utilisé pour injecter JwtService.
     *
     * @param jwtService service responsable de la gestion des tokens JWT
     */
    public JwtFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    /**
     * Méthode exécutée automatiquement à chaque requête HTTP.
     *
     * Elle intercepte la requête, vérifie la présence d'un token JWT,
     * puis authentifie l'utilisateur si le token est valide.
     *
     * @param request requête HTTP entrante
     * @param response réponse HTTP
     * @param filterChain chaîne des filtres de sécurité
     * @throws ServletException en cas d'erreur liée au servlet
     * @throws IOException en cas d'erreur d'entrée/sortie
     */
    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        /*
         * Récupération du header Authorization.
         *
         * Le frontend doit envoyer le token sous cette forme :
         * Authorization: Bearer token_jwt
         */
        String authHeader = request.getHeader("Authorization");

        /*
         * Si le header Authorization est absent ou ne commence pas par "Bearer ",
         * cela signifie qu'aucun token JWT valide n'a été envoyé.
         *
         * Dans ce cas, on laisse la requête continuer.
         * SecurityConfig décidera ensuite si cette route est publique
         * ou si elle nécessite une authentification.
         */
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        /*
         * Extraction du token JWT.
         *
         * On supprime les 7 premiers caractères correspondant à "Bearer "
         * pour garder uniquement le token.
         */
        String token = authHeader.substring(7);

        try {
            /*
             * Extraction de l'email et du rôle depuis le token JWT.
             *
             * L'email représente l'identité de l'utilisateur.
             * Le rôle permet de connaître ses permissions : USER ou ADMIN.
             */
            String email = jwtService.extractEmail(token);
            String role = jwtService.extractRole(token);

            /*
             * Si l'email et le rôle sont valides, et si aucun utilisateur
             * n'est encore authentifié dans le contexte de sécurité,
             * on crée une authentification Spring Security.
             */
            if (email != null && role != null
                    && SecurityContextHolder.getContext().getAuthentication() == null) {

                /*
                 * Création d'un objet d'authentification.
                 *
                 * Le premier paramètre représente l'identité de l'utilisateur.
                 * Ici, on utilise l'email.
                 *
                 * Le deuxième paramètre représente le mot de passe.
                 * Il est mis à null car le mot de passe n'est pas nécessaire
                 * après la validation du token.
                 *
                 * Le troisième paramètre contient les rôles de l'utilisateur.
                 * Spring Security attend généralement les rôles sous la forme :
                 * ROLE_USER ou ROLE_ADMIN.
                 */
                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(
                                email,
                                null,
                                List.of(new SimpleGrantedAuthority("ROLE_" + role))
                        );

                /*
                 * Enregistrement de l'utilisateur authentifié dans le contexte
                 * de sécurité de Spring.
                 *
                 * Après cette étape, Spring considère l'utilisateur comme connecté
                 * pendant le traitement de cette requête.
                 */
                SecurityContextHolder.getContext().setAuthentication(auth);
            }

        } catch (Exception e) {
            /*
             * Si une erreur se produit pendant la lecture du token,
             * cela signifie que le token est invalide, expiré ou mal formé.
             */
            System.out.println("Token invalide : " + e.getMessage());

            /*
             * On vide le contexte de sécurité pour éviter de garder
             * une authentification incorrecte.
             *
             * La requête continue, mais si la route nécessite une connexion,
             * Spring Security refusera l'accès.
             */
            SecurityContextHolder.clearContext();
        }

        /*
         * Passage de la requête au filtre suivant.
         *
         * Cette ligne est obligatoire pour que la requête continue
         * son chemin dans l'application.
         */
        filterChain.doFilter(request, response);
    }
}