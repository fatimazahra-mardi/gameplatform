package com.example.gameplatform.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * PasswordConfig est une classe de configuration Spring Boot.
 *
 * Elle permet de déclarer un bean PasswordEncoder qui sera utilisé
 * dans toute l'application pour chiffrer les mots de passe des utilisateurs.
 *
 * Le chiffrement des mots de passe est une étape très importante
 * dans une application sécurisée, car il évite de stocker les mots
 * de passe en clair dans la base de données.
 */
@Configuration
public class PasswordConfig {

    /**
     * Déclaration d'un bean PasswordEncoder.
     *
     * L'annotation @Bean indique à Spring que l'objet retourné par cette méthode
     * doit être géré par le conteneur Spring.
     *
     * Ce bean pourra ensuite être injecté automatiquement dans d'autres classes,
     * par exemple dans UserService ou AdminInitializer.
     *
     * BCryptPasswordEncoder utilise l'algorithme BCrypt pour hasher les mots de passe.
     * BCrypt est recommandé car il ajoute automatiquement un salt et rend les attaques
     * par force brute plus difficiles.
     *
     * @return une instance de BCryptPasswordEncoder utilisée pour sécuriser les mots de passe
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /*
     * Comparaison :
     *
     * Avec Spring Boot :
     * - On déclare simplement un bean PasswordEncoder.
     * - Spring peut ensuite l'injecter automatiquement dans les classes qui en ont besoin.
     * - BCryptPasswordEncoder est déjà intégré avec Spring Security.
     * - Le code est plus propre, plus sécurisé et plus facile à maintenir.
     *
     * Sans Spring Boot :
     * - Il faudrait créer manuellement l'objet de chiffrement.
     * - Il faudrait gérer soi-même son utilisation dans les différentes classes.
     * - Il faudrait parfois utiliser des bibliothèques externes.
     * - Le risque d'erreurs de sécurité est plus élevé.
     */
}