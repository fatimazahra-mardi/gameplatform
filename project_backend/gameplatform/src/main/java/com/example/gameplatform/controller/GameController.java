package com.example.gameplatform.controller;

import com.example.gameplatform.model.Game;
import com.example.gameplatform.service.GameService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * GameController est le contrôleur responsable de la gestion des jeux.
 *
 * Cette classe expose des endpoints REST permettant de réaliser les opérations CRUD :
 * - Create : ajouter un nouveau jeu
 * - Read : consulter les jeux
 * - Update : modifier un jeu existant
 * - Delete : supprimer un jeu
 *
 * Elle permet aussi de filtrer les jeux selon un mot-clé ou une catégorie.
 *
 * L'annotation @RestController indique que cette classe retourne directement
 * des données, généralement au format JSON.
 *
 * L'annotation @RequestMapping("/api/games") définit le chemin principal
 * de toutes les routes de ce contrôleur.
 *
 * L'annotation @CrossOrigin permet au frontend React, exécuté sur
 * http://localhost:3000, d'accéder aux API de ce backend Spring Boot.
 */
@RestController
@RequestMapping("/api/games")
@CrossOrigin(origins = "http://localhost:3000")
public class GameController {

    /**
     * Service métier utilisé pour gérer les opérations liées aux jeux.
     * Le contrôleur ne contient pas la logique métier directement ;
     * il délègue cette responsabilité à GameService.
     */
    private final GameService gameService;

    /**
     * Constructeur utilisé pour injecter GameService.
     *
     * L'injection par constructeur est une bonne pratique en Spring Boot,
     * car elle rend le code plus propre, plus testable et plus maintenable.
     *
     * @param gameService service de gestion des jeux
     */
    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    /**
     * Endpoint permettant d'ajouter un nouveau jeu.
     *
     * La méthode reçoit un objet Game depuis le corps de la requête HTTP.
     * L'annotation @RequestBody transforme automatiquement le JSON reçu
     * en objet Java de type Game.
     *
     * URL : POST /api/games
     *
     * @param game objet contenant les informations du jeu à ajouter
     * @return le jeu ajouté
     */
    @PostMapping
    public Game addGame(@RequestBody Game game) {
        return gameService.addGame(game);
    }

    /**
     * Endpoint permettant d'afficher la liste de tous les jeux.
     *
     * Cette méthode appelle GameService pour récupérer tous les jeux
     * enregistrés dans la base de données.
     *
     * URL : GET /api/games
     *
     * @return une liste contenant tous les jeux
     */
    @GetMapping
    public List<Game> getAllGames() {
        return gameService.getAllGames();
    }

    /**
     * Endpoint permettant d'afficher un jeu spécifique à partir de son identifiant.
     *
     * L'annotation @PathVariable permet de récupérer la valeur de l'id
     * directement depuis l'URL.
     *
     * Exemple : GET /api/games/1
     *
     * @param id identifiant du jeu recherché
     * @return le jeu correspondant à l'identifiant donné
     */
    @GetMapping("/{id}")
    public Game getGameById(@PathVariable Long id) {
        return gameService.getGameById(id);
    }

    /**
     * Endpoint permettant de modifier un jeu existant.
     *
     * L'id du jeu à modifier est récupéré depuis l'URL avec @PathVariable.
     * Les nouvelles informations du jeu sont récupérées depuis le corps
     * de la requête avec @RequestBody.
     *
     * Exemple : PUT /api/games/1
     *
     * @param id identifiant du jeu à modifier
     * @param game objet contenant les nouvelles informations du jeu
     * @return le jeu après modification
     */
    @PutMapping("/{id}")
    public Game updateGame(@PathVariable Long id, @RequestBody Game game) {
        return gameService.updateGame(id, game);
    }

    /**
     * Endpoint permettant de supprimer un jeu.
     *
     * L'id du jeu à supprimer est envoyé dans l'URL.
     *
     * Exemple : DELETE /api/games/1
     *
     * @param id identifiant du jeu à supprimer
     */
    @DeleteMapping("/{id}")
    public void deleteGame(@PathVariable Long id) {
        gameService.deleteGame(id);
    }

    /**
     * Endpoint permettant de filtrer les jeux.
     *
     * Cette méthode permet de rechercher des jeux selon :
     * - un mot-clé
     * - une catégorie
     *
     * Les paramètres sont optionnels grâce à required = false.
     * Cela signifie que l'utilisateur peut filtrer par mot-clé seulement,
     * par catégorie seulement, par les deux, ou ne rien préciser.
     *
     * Exemples :
     * GET /api/games/filter?keyword=mario
     * GET /api/games/filter?category=action
     * GET /api/games/filter?keyword=mario&category=adventure
     *
     * @param keyword mot-clé utilisé pour rechercher un jeu
     * @param category catégorie utilisée pour filtrer les jeux
     * @return une liste de jeux correspondant aux critères de recherche
     */
    @GetMapping("/filter")
    public List<Game> filterGames(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category
    ) {
        return gameService.filterGames(keyword, category);
    }
}