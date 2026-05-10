package com.example.gameplatform.repository;

import com.example.gameplatform.model.Score;
import com.example.gameplatform.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * ScoreRepository est l'interface responsable de l'accès aux données
 * de l'entité Score.
 *
 * Elle permet de gérer les scores enregistrés par les utilisateurs.
 *
 * En héritant de JpaRepository, elle dispose automatiquement des méthodes
 * CRUD de base comme save(), findAll(), findById() et deleteById().
 */
public interface ScoreRepository extends JpaRepository<Score, Long> {

    /**
     * Récupère l'historique des scores d'un utilisateur connecté.
     *
     * Les scores sont triés par date de jeu, du plus récent au plus ancien.
     *
     * Cette méthode est utile pour afficher les dernières parties jouées
     * par l'utilisateur.
     *
     * @param user utilisateur connecté
     * @return liste des scores de l'utilisateur triés par date décroissante
     */
    List<Score> findByUserOrderByPlayedAtDesc(User user);

    /**
     * Récupère les 5 meilleurs scores d'un utilisateur.
     *
     * Les résultats sont triés du score le plus élevé au score le plus faible.
     *
     * Cette méthode permet d'afficher les meilleures performances personnelles
     * de l'utilisateur connecté.
     *
     * @param user utilisateur connecté
     * @return liste des 5 meilleurs scores de l'utilisateur
     */
    List<Score> findTop5ByUserOrderByScoreDesc(User user);

    /**
     * Récupère tous les scores d'un utilisateur triés par score décroissant.
     *
     * Cette méthode peut être utilisée pour afficher un classement personnel
     * complet de l'utilisateur.
     *
     * @param user utilisateur connecté
     * @return liste des scores de l'utilisateur triés du meilleur au plus faible
     */
    List<Score> findByUserOrderByScoreDesc(User user);

    /**
     * Récupère le top 10 des meilleurs scores pour un jeu donné.
     *
     * Cette méthode permet de créer un leaderboard global.
     * Les scores sont triés du plus grand au plus petit.
     *
     * @param gameTitle titre du jeu concerné
     * @return liste des 10 meilleurs scores pour ce jeu
     */
    List<Score> findTop10ByGameTitleOrderByScoreDesc(String gameTitle);
}