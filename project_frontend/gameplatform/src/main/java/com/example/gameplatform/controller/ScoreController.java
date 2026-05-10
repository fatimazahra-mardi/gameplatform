package com.example.gameplatform.controller;

import com.example.gameplatform.dto.ScoreRequest;
import com.example.gameplatform.model.Score;
import com.example.gameplatform.service.ScoreService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * ScoreController est le contrôleur responsable de la gestion des scores.
 *
 * Cette classe expose des endpoints REST permettant de :
 * - enregistrer le score d'un utilisateur connecté
 * - afficher les scores de l'utilisateur connecté
 * - afficher les meilleurs scores de l'utilisateur connecté
 * - afficher le classement des meilleurs joueurs pour un jeu donné
 *
 * L'annotation @RestController indique que cette classe est un contrôleur REST.
 * Les méthodes retournent directement des données au format JSON.
 *
 * L'annotation @RequestMapping("/api/scores") définit le chemin principal
 * de toutes les routes de ce contrôleur.
 *
 * L'annotation @CrossOrigin autorise les requêtes provenant du frontend React
 * exécuté sur http://localhost:3000.
 */
@RestController
@RequestMapping("/api/scores")
@CrossOrigin(origins = "http://localhost:3000")
public class ScoreController {

    /**
     * Service métier utilisé pour gérer les opérations liées aux scores.
     *
     * Le contrôleur ne traite pas directement la logique métier.
     * Il reçoit les requêtes HTTP, récupère les données nécessaires,
     * puis délègue le traitement au ScoreService.
     */
    private final ScoreService scoreService;

    /**
     * Constructeur utilisé pour injecter ScoreService.
     *
     * L'injection par constructeur est recommandée dans Spring Boot,
     * car elle rend le code plus clair, plus maintenable et plus facile à tester.
     *
     * @param scoreService service de gestion des scores
     */
    public ScoreController(ScoreService scoreService) {
        this.scoreService = scoreService;
    }

    /**
     * Endpoint permettant d'enregistrer le score d'un utilisateur connecté.
     *
     * Cette méthode reçoit les informations du score depuis le corps
     * de la requête HTTP sous forme d'un objet ScoreRequest.
     *
     * L'objet Authentication est fourni automatiquement par Spring Security.
     * Il contient les informations de l'utilisateur authentifié grâce au token JWT.
     *
     * authentication.getName() permet de récupérer l'identifiant de l'utilisateur
     * connecté. Dans ce projet, cet identifiant correspond généralement à l'email.
     *
     * URL : POST /api/scores
     *
     * @param request objet contenant le titre du jeu, le score et le niveau
     * @param authentication objet contenant les informations de l'utilisateur connecté
     * @return le score enregistré
     */
    @PostMapping
    public Score saveScore(
            @RequestBody ScoreRequest request,
            Authentication authentication
    ) {
        String identifier = authentication.getName();

        /*
         * Ces affichages servent au débogage pendant le développement.
         * Ils permettent de vérifier les données reçues depuis le frontend.
         *
         * En production, il est préférable d'utiliser un logger comme SLF4J
         * au lieu de System.out.println.
         */
        System.out.println("Connected user: " + identifier);
        System.out.println("Game: " + request.getGameTitle());
        System.out.println("Score: " + request.getScore());
        System.out.println("Level: " + request.getLevel());

        return scoreService.saveScore(request, identifier);
    }

    /**
     * Endpoint permettant de récupérer tous les scores de l'utilisateur connecté.
     *
     * L'utilisateur est identifié grâce à l'objet Authentication.
     * Le contrôleur récupère son identifiant, puis appelle ScoreService
     * pour obtenir la liste de ses scores.
     *
     * URL : GET /api/scores/me
     *
     * @param authentication objet contenant les informations de l'utilisateur connecté
     * @return liste des scores de l'utilisateur connecté
     */
    @GetMapping("/me")
    public List<Score> getMyScores(Authentication authentication) {
        String identifier = authentication.getName();

        return scoreService.getMyScores(identifier);
    }

    /**
     * Endpoint permettant de récupérer les meilleurs scores
     * de l'utilisateur connecté.
     *
     * Cette méthode permet d'afficher uniquement les meilleurs résultats
     * réalisés par l'utilisateur authentifié.
     *
     * URL : GET /api/scores/me/best
     *
     * @param authentication objet contenant les informations de l'utilisateur connecté
     * @return liste des meilleurs scores de l'utilisateur connecté
     */
    @GetMapping("/me/best")
    public List<Score> getMyBestScores(Authentication authentication) {
        String identifier = authentication.getName();

        return scoreService.getMyBestScores(identifier);
    }

    /**
     * Endpoint permettant d'afficher le classement des joueurs
     * pour un jeu spécifique.
     *
     * Le titre du jeu est récupéré depuis l'URL grâce à @PathVariable.
     * Le service ScoreService retourne ensuite les meilleurs scores
     * associés à ce jeu.
     *
     * Exemple :
     * GET /api/scores/leaderboard/Mario
     *
     * @param gameTitle titre du jeu concerné par le classement
     * @return liste des meilleurs scores pour le jeu donné
     */
    @GetMapping("/leaderboard/{gameTitle}")
    public List<Score> getLeaderboard(@PathVariable String gameTitle) {
        return scoreService.getLeaderboard(gameTitle);
    }
}