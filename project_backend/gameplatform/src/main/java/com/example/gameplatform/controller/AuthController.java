package com.example.gameplatform.controller;

import com.example.gameplatform.dto.LoginRequest;
import com.example.gameplatform.dto.VerifyRequest;
import com.example.gameplatform.model.User;
import com.example.gameplatform.security.JwtService;
import com.example.gameplatform.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

/**
 * AuthController est le contrôleur responsable de la gestion
 * de l'authentification des utilisateurs.
 *
 * Cette classe expose plusieurs endpoints REST permettant de :
 * - créer un nouveau compte utilisateur
 * - vérifier l'adresse email avec un code
 * - connecter un utilisateur
 * - récupérer le profil de l'utilisateur connecté
 *
 * L'annotation @RestController indique que cette classe est un contrôleur REST.
 * Les méthodes retournent directement des données au format JSON ou texte,
 * contrairement à @Controller qui retourne généralement des vues HTML.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    /**
     * Service métier utilisé pour gérer les opérations liées aux utilisateurs :
     * inscription, connexion, vérification de l'email et recherche par email.
     */
    private final UserService userService;

    /**
     * Service responsable de la génération et de la gestion des tokens JWT.
     * Le JWT permet d'authentifier l'utilisateur après sa connexion.
     */
    private final JwtService jwtService;

    /**
     * Constructeur utilisé pour injecter les dépendances nécessaires.
     *
     * L'injection par constructeur est recommandée dans Spring Boot,
     * car elle rend le code plus clair, plus testable et plus sécurisé.
     *
     * @param userService service de gestion des utilisateurs
     * @param jwtService service de génération des tokens JWT
     */
    public AuthController(UserService userService, JwtService jwtService) {
        this.userService = userService;
        this.jwtService = jwtService;
    }

    /**
     * Endpoint d'inscription d'un nouvel utilisateur.
     *
     * Cette méthode reçoit les informations de l'utilisateur depuis le corps
     * de la requête HTTP, puis appelle le service UserService pour créer
     * un compte utilisateur.
     *
     * Le compte créé n'est pas directement activé. Un code de vérification
     * est généralement généré et envoyé à l'utilisateur par email.
     *
     * URL : POST /api/auth/register
     *
     * @param user objet contenant les informations du nouvel utilisateur
     * @return l'utilisateur créé
     */
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userService.register(user);
    }

    /**
     * Endpoint de vérification de l'adresse email.
     *
     * Cette méthode reçoit un email et un code de vérification à 6 chiffres.
     * Elle appelle ensuite le service UserService pour valider le compte.
     *
     * URL : POST /api/auth/verify
     *
     * @param request objet contenant l'email et le code de vérification
     * @return message indiquant que l'email a été vérifié avec succès
     */
    @PostMapping("/verify")
    public String verifyEmail(@RequestBody VerifyRequest request) {
        userService.verifyEmail(request.getEmail(), request.getCode());
        return "Email verified successfully";
    }

    /**
     * Endpoint de connexion d'un utilisateur.
     *
     * Cette méthode reçoit l'email et le mot de passe de l'utilisateur.
     * Le service UserService vérifie les identifiants et s'assure que
     * le compte est bien vérifié.
     *
     * Si l'authentification réussit, un token JWT est généré.
     * Ce token sera ensuite utilisé par le client pour accéder aux routes protégées.
     *
     * URL : POST /api/auth/login
     *
     * @param request objet contenant l'email et le mot de passe
     * @return token JWT contenant l'email et le rôle de l'utilisateur
     */
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        User user = userService.login(request.getEmail(), request.getPassword());

        return jwtService.generateToken(user.getEmail(), user.getRole().name());
    }

    /**
     * Endpoint permettant de récupérer le profil de l'utilisateur connecté.
     *
     * Cette route est protégée par Spring Security.
     * L'objet Authentication contient les informations de l'utilisateur
     * authentifié grâce au token JWT envoyé dans la requête.
     *
     * authentication.getName() permet de récupérer l'email de l'utilisateur
     * connecté, puis le service UserService cherche l'utilisateur correspondant.
     *
     * URL : GET /api/auth/profile
     *
     * @param authentication objet fourni par Spring Security contenant les informations de l'utilisateur connecté
     * @return les informations du profil utilisateur
     */
    @GetMapping("/profile")
    public User profile(Authentication authentication) {
        String email = authentication.getName();
        return userService.findByEmail(email);
    }
}