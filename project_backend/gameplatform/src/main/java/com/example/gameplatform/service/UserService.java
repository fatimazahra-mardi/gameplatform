package com.example.gameplatform.service;

import com.example.gameplatform.model.Role;
import com.example.gameplatform.model.User;
import com.example.gameplatform.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Random;

/**
 * UserService est le service responsable de la logique métier
 * liée aux utilisateurs.
 *
 * Il permet de gérer :
 * - l'inscription
 * - la vérification de l'email
 * - la connexion
 * - la recherche d'un utilisateur par email
 *
 * Cette classe utilise UserRepository pour accéder à la base de données,
 * PasswordEncoder pour chiffrer les mots de passe,
 * et EmailService pour envoyer le code de vérification.
 */
@Service
public class UserService {

    /**
     * Repository utilisé pour gérer les utilisateurs dans la base de données.
     */
    private final UserRepository userRepository;

    /**
     * PasswordEncoder utilisé pour chiffrer et vérifier les mots de passe.
     */
    private final PasswordEncoder passwordEncoder;

    /**
     * Service utilisé pour envoyer le code de vérification par email.
     */
    private final EmailService emailService;

    /**
     * Constructeur utilisé pour injecter les dépendances nécessaires.
     *
     * @param userRepository repository de gestion des utilisateurs
     * @param passwordEncoder outil de chiffrement des mots de passe
     * @param emailService service d'envoi d'emails
     */
    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       EmailService emailService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }

    /**
     * Inscrit un nouvel utilisateur dans l'application.
     *
     * Étapes de l'inscription :
     * 1. vérifier si l'email existe déjà
     * 2. générer un code de vérification
     * 3. chiffrer le mot de passe
     * 4. donner le rôle USER
     * 5. désactiver le compte jusqu'à la vérification
     * 6. sauvegarder l'utilisateur
     * 7. envoyer le code par email
     *
     * @param user utilisateur à inscrire
     * @return utilisateur sauvegardé
     */
    public User register(User user) {

        /*
         * Vérifie si un utilisateur possède déjà cet email.
         * Si oui, l'inscription est refusée.
         */
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        /*
         * Génération d'un code de vérification à 6 chiffres.
         */
        String code = generateVerificationCode();

        /*
         * Chiffrement du mot de passe avant son enregistrement.
         * Le mot de passe ne doit jamais être stocké en clair.
         */
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        /*
         * Attribution du rôle USER par défaut.
         */
        user.setRole(Role.USER);

        /*
         * Le compte est désactivé jusqu'à la vérification de l'email.
         */
        user.setEnabled(false);

        /*
         * Association du code de vérification à l'utilisateur.
         */
        user.setVerificationCode(code);

        /*
         * Sauvegarde de l'utilisateur dans la base de données.
         */
        User savedUser = userRepository.save(user);

        /*
         * Envoi du code de vérification par email.
         */
        emailService.sendVerificationCode(user.getEmail(), code);

        /*
         * Message affiché dans la console pour le débogage.
         * En production, il est préférable d'utiliser un logger.
         */
        System.out.println("Code envoyé par email à : " + user.getEmail());

        return savedUser;
    }

    /**
     * Vérifie l'adresse email d'un utilisateur.
     *
     * Cette méthode compare le code envoyé par l'utilisateur avec celui
     * stocké dans la base de données.
     *
     * Si le code est correct, le compte est activé et le code est supprimé.
     *
     * @param email email de l'utilisateur
     * @param code code de vérification saisi par l'utilisateur
     * @return utilisateur après vérification
     */
    public User verifyEmail(String email, String code) {

        /*
         * Recherche de l'utilisateur par email.
         */
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        /*
         * Vérifie si le compte est déjà activé.
         */
        if (user.isEnabled()) {
            throw new RuntimeException("Account already verified");
        }

        /*
         * Vérifie si le code est null ou incorrect.
         */
        if (user.getVerificationCode() == null || !user.getVerificationCode().equals(code)) {
            throw new RuntimeException("Invalid verification code");
        }

        /*
         * Activation du compte utilisateur.
         */
        user.setEnabled(true);

        /*
         * Suppression du code de vérification après validation.
         */
        user.setVerificationCode(null);

        /*
         * Sauvegarde des modifications.
         */
        return userRepository.save(user);
    }

    /**
     * Connecte un utilisateur.
     *
     * La méthode vérifie :
     * - si l'utilisateur existe
     * - si son compte est activé
     * - si le mot de passe saisi correspond au mot de passe chiffré
     *
     * Si tout est correct, l'utilisateur est retourné au contrôleur.
     * Le contrôleur pourra ensuite générer le token JWT.
     *
     * @param email email de l'utilisateur
     * @param password mot de passe saisi
     * @return utilisateur connecté
     */
    public User login(String email, String password) {

        /*
         * Recherche de l'utilisateur par email.
         */
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        /*
         * Refuse la connexion si le compte n'est pas encore vérifié.
         */
        if (!user.isEnabled()) {
            throw new RuntimeException("Account not verified");
        }

        /*
         * Vérifie que le mot de passe saisi correspond au mot de passe chiffré.
         */
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return user;
    }

    /**
     * Recherche un utilisateur par son email.
     *
     * Cette méthode est utilisée par exemple pour récupérer le profil
     * de l'utilisateur connecté.
     *
     * @param email email de l'utilisateur
     * @return utilisateur trouvé
     */
    public User findByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    /**
     * Génère un code de vérification à 6 chiffres.
     *
     * Le code généré est compris entre 100000 et 999999.
     *
     * @return code de vérification sous forme de texte
     */
    private String generateVerificationCode() {
        Random random = new Random();
        int code = 100000 + random.nextInt(900000);
        return String.valueOf(code);
    }
}