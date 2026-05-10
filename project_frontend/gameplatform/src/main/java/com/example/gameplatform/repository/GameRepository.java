package com.example.gameplatform.repository;

import com.example.gameplatform.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * GameRepository est l'interface responsable de l'accès aux données
 * de l'entité Game.
 *
 * Elle hérite de JpaRepository, ce qui permet d'utiliser directement
 * plusieurs méthodes prédéfinies comme :
 * - save()
 * - findAll()
 * - findById()
 * - deleteById()
 *
 * Grâce à Spring Data JPA, il n'est pas nécessaire d'écrire manuellement
 * les requêtes SQL pour les opérations simples.
 */
public interface GameRepository extends JpaRepository<Game, Long> {

    /**
     * Recherche les jeux dont le titre contient un mot-clé donné,
     * sans tenir compte des majuscules et minuscules.
     *
     * Exemple :
     * Si title = "mario", cette méthode peut trouver :
     * - "Mario Kart"
     * - "Super Mario"
     *
     * @param title mot-clé recherché dans le titre du jeu
     * @return liste des jeux correspondant au titre recherché
     */
    List<Game> findByTitleContainingIgnoreCase(String title);

    /**
     * Recherche les jeux appartenant à une catégorie donnée,
     * sans tenir compte des majuscules et minuscules.
     *
     * Exemple :
     * Si category = "action", cette méthode peut trouver :
     * - "Action"
     * - "ACTION"
     * - "action"
     *
     * @param category catégorie du jeu
     * @return liste des jeux correspondant à cette catégorie
     */
    List<Game> findByCategoryIgnoreCase(String category);

    /**
     * Recherche les jeux en combinant deux critères :
     * - le titre contient un mot-clé
     * - la catégorie correspond à une catégorie donnée
     *
     * La recherche ignore les majuscules et minuscules.
     *
     * Cette méthode est utile pour filtrer les jeux de manière plus précise.
     *
     * @param title mot-clé recherché dans le titre
     * @param category catégorie du jeu
     * @return liste des jeux correspondant aux deux critères
     */
    List<Game> findByTitleContainingIgnoreCaseAndCategoryIgnoreCase(String title, String category);
}