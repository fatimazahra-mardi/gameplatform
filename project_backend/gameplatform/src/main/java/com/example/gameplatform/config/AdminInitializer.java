package com.example.gameplatform.config;

import com.example.gameplatform.model.Role;
import com.example.gameplatform.model.User;
import com.example.gameplatform.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * AdminInitializer est une classe de configuration utilisée pour créer
 * automatiquement un compte administrateur au démarrage de l'application.
 *
 * Elle implémente l'interface CommandLineRunner, ce qui signifie que la méthode
 * run() sera exécutée automatiquement après le lancement de l'application Spring Boot.
 *
 * L'objectif principal de cette classe est de garantir qu'un compte ADMIN
 * existe toujours dans la base de données.
 */
@Component
public class AdminInitializer implements CommandLineRunner {

    /**
     * Repository utilisé pour accéder aux données des utilisateurs.
     * Il permet de vérifier si l'administrateur existe déjà et de l'enregistrer
     * dans la base de données si nécessaire.
     */
    private final UserRepository userRepository;

    /**
     * PasswordEncoder est utilisé pour chiffrer le mot de passe
     * avant de l'enregistrer dans la base de données.
     *
     * Cela permet d'éviter de stocker le mot de passe en texte clair,
     * ce qui améliore la sécurité de l'application.
     */
    private final PasswordEncoder passwordEncoder;

    /**
     * Constructeur utilisé pour injecter les dépendances nécessaires.
     *
     * L'injection par constructeur est recommandée dans Spring Boot,
     * car elle rend le code plus clair, plus sécurisé et plus facile à tester.
     *
     * @param userRepository repository de gestion des utilisateurs
     * @param passwordEncoder outil de chiffrement des mots de passe
     */
    public AdminInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Méthode exécutée automatiquement au démarrage de l'application.
     *
     * Elle vérifie d'abord si un administrateur avec l'email défini existe déjà.
     * Si aucun administrateur n'est trouvé, elle crée un nouvel utilisateur
     * avec le rôle ADMIN, active son compte, chiffre son mot de passe,
     * puis l'enregistre dans la base de données.
     *
     * @param args arguments passés au démarrage de l'application
     */
    @Override
    public void run(String... args) {

        /*
         * Email utilisé pour le compte administrateur par défaut.
         * Cet email servira aussi d'identifiant de connexion.
         */
        String adminEmail = "admin@test.com";

        /*
         * Vérifie si un utilisateur avec cet email existe déjà.
         * Cela évite de créer plusieurs comptes administrateurs identiques
         * à chaque démarrage de l'application.
         */
        if (userRepository.findByEmail(adminEmail).isEmpty()) {
            User admin = new User();

            /*
             * Initialisation des informations du compte administrateur.
             */
            admin.setUsername("admin");
            admin.setEmail(adminEmail);

            /*
             * Le mot de passe est chiffré avant d'être sauvegardé.
             * Ici, le mot de passe initial est "123456".
             */
            admin.setPassword(passwordEncoder.encode("123456"));

            /*
             * Attribution du rôle ADMIN à l'utilisateur.
             * Ce rôle permet d'accéder aux fonctionnalités réservées
             * aux administrateurs.
             */
            admin.setRole(Role.ADMIN);

            /*
             * Le compte administrateur est activé directement.
             * Il n'a donc pas besoin de passer par la vérification email.
             */
            admin.setEnabled(true);

            /*
             * Aucun code de vérification n'est nécessaire pour l'administrateur,
             * car son compte est déjà activé.
             */
            admin.setVerificationCode(null);

            /*
             * Enregistrement du compte administrateur dans la base de données.
             */
            userRepository.save(admin);

            System.out.println("Admin créé avec succès : " + adminEmail);
        } else {
            /*
             * Si l'administrateur existe déjà, aucun nouveau compte n'est créé.
             */
            System.out.println("Admin existe déjà : " + adminEmail);
        }
    }
}