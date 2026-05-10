package com.example.gameplatform.service;

import com.example.gameplatform.model.Game;
import com.example.gameplatform.repository.GameRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * GameService est le service responsable de la logique métier liée aux jeux.
 *
 * Il joue le rôle d'intermédiaire entre le contrôleur GameController
 * et le repository GameRepository.
 *
 * Le contrôleur reçoit les requêtes HTTP, puis appelle ce service.
 * Le service applique la logique métier et utilise le repository
 * pour accéder à la base de données.
 */
@Service
public class GameService {

    /**
     * Repository utilisé pour accéder aux données des jeux.
     */
    private final GameRepository gameRepository;

    /**
     * Constructeur utilisé pour injecter GameRepository.
     *
     * @param gameRepository repository de gestion des jeux
     */
    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    /**
     * Ajoute un nouveau jeu dans la base de données.
     *
     * @param game objet Game contenant les informations du jeu
     * @return le jeu enregistré
     */
    public Game addGame(Game game) {
        return gameRepository.save(game);
    }

    /**
     * Récupère tous les jeux enregistrés dans la base de données.
     *
     * @return liste de tous les jeux
     */
    public List<Game> getAllGames() {
        return gameRepository.findAll();
    }

    /**
     * Recherche un jeu par son identifiant.
     *
     * Si aucun jeu n'est trouvé, une exception est levée.
     *
     * @param id identifiant du jeu recherché
     * @return le jeu correspondant à l'id
     */
    public Game getGameById(Long id) {
        return gameRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Game not found with id: " + id));
    }

    /**
     * Modifie les informations d'un jeu existant.
     *
     * La méthode commence par chercher le jeu à modifier.
     * Ensuite, elle remplace ses anciennes valeurs par les nouvelles.
     * Enfin, elle sauvegarde le jeu modifié dans la base de données.
     *
     * @param id identifiant du jeu à modifier
     * @param newGame objet contenant les nouvelles informations du jeu
     * @return le jeu après modification
     */
    public Game updateGame(Long id, Game newGame) {
        Game game = getGameById(id);

        /*
         * Mise à jour des informations du jeu.
         */
        game.setTitle(newGame.getTitle());
        game.setDescription(newGame.getDescription());
        game.setCategory(newGame.getCategory());
        game.setImageUrl(newGame.getImageUrl());
        game.setPlayUrl(newGame.getPlayUrl());

        /*
         * Sauvegarde du jeu modifié.
         */
        return gameRepository.save(game);
    }

    /**
     * Supprime un jeu à partir de son identifiant.
     *
     * @param id identifiant du jeu à supprimer
     */
    public void deleteGame(Long id) {
        gameRepository.deleteById(id);
    }

    /**
     * Filtre les jeux selon un mot-clé et/ou une catégorie.
     *
     * Les deux paramètres sont optionnels :
     * - si keyword et category sont présents, on filtre par titre et catégorie
     * - si keyword seulement est présent, on filtre par titre
     * - si category seulement est présent, on filtre par catégorie
     * - si aucun filtre n'est fourni, on retourne tous les jeux
     *
     * @param keyword mot-clé recherché dans le titre du jeu
     * @param category catégorie du jeu
     * @return liste des jeux correspondant aux critères
     */
    public List<Game> filterGames(String keyword, String category) {
        boolean hasKeyword = keyword != null && !keyword.trim().isEmpty();
        boolean hasCategory = category != null && !category.trim().isEmpty();

        /*
         * Cas 1 : recherche par mot-clé et catégorie.
         */
        if (hasKeyword && hasCategory) {
            return gameRepository.findByTitleContainingIgnoreCaseAndCategoryIgnoreCase(
                    keyword.trim(),
                    category.trim()
            );
        }

        /*
         * Cas 2 : recherche uniquement par mot-clé.
         */
        if (hasKeyword) {
            return gameRepository.findByTitleContainingIgnoreCase(keyword.trim());
        }

        /*
         * Cas 3 : recherche uniquement par catégorie.
         */
        if (hasCategory) {
            return gameRepository.findByCategoryIgnoreCase(category.trim());
        }

        /*
         * Cas 4 : aucun filtre, on retourne tous les jeux.
         */
        return gameRepository.findAll();
    }
}