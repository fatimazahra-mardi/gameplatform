package com.example.gameplatform.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * La classe Score représente l'entité Score dans l'application.
 *
 * Elle permet de stocker les résultats réalisés par les utilisateurs
 * lorsqu'ils jouent à un jeu.
 *
 * Chaque objet Score correspond à une ligne dans la table "scores".
 */
@Entity
@Table(name = "scores")
public class Score {

    /**
     * Identifiant unique du score.
     *
     * @Id définit la clé primaire.
     * @GeneratedValue(strategy = GenerationType.IDENTITY) permet
     * à la base de données de générer automatiquement l'identifiant.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Titre du jeu associé au score.
     *
     * Ce champ permet de savoir dans quel jeu le score a été réalisé.
     */
    private String gameTitle;

    /**
     * Score obtenu par l'utilisateur.
     */
    private int score;

    /**
     * Niveau atteint par l'utilisateur dans le jeu.
     */
    private int level;

    /**
     * Date et heure auxquelles le score a été enregistré.
     *
     * Le type LocalDateTime permet de stocker une date avec une heure.
     */
    private LocalDateTime playedAt;

    /**
     * Utilisateur associé à ce score.
     *
     * @ManyToOne signifie que plusieurs scores peuvent appartenir
     * à un seul utilisateur.
     *
     * @JoinColumn(name = "user_id") indique que la table scores contient
     * une colonne user_id qui fait référence à l'utilisateur.
     *
     * @JsonIgnore évite d'afficher l'objet User dans la réponse JSON.
     * Cela permet d'éviter les boucles infinies lors de la sérialisation JSON
     * et de ne pas exposer inutilement les informations de l'utilisateur.
     */
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    /**
     * Constructeur vide obligatoire pour JPA.
     *
     * JPA utilise ce constructeur pour créer des objets Score
     * lors de la récupération des données depuis la base.
     */
    public Score() {
    }

    /**
     * Constructeur avec paramètres.
     *
     * Il permet de créer rapidement un score avec les informations principales.
     * La date playedAt est définie automatiquement avec la date et l'heure actuelles.
     *
     * @param gameTitle titre du jeu
     * @param score score obtenu
     * @param level niveau atteint
     * @param user utilisateur associé au score
     */
    public Score(String gameTitle, int score, int level, User user) {
        this.gameTitle = gameTitle;
        this.score = score;
        this.level = level;
        this.user = user;
        this.playedAt = LocalDateTime.now();
    }

    /**
     * Retourne l'identifiant du score.
     *
     * @return id du score
     */
    public Long getId() {
        return id;
    }

    /**
     * Retourne le titre du jeu.
     *
     * @return titre du jeu
     */
    public String getGameTitle() {
        return gameTitle;
    }

    /**
     * Modifie le titre du jeu.
     *
     * @param gameTitle titre du jeu
     */
    public void setGameTitle(String gameTitle) {
        this.gameTitle = gameTitle;
    }

    /**
     * Retourne le score obtenu.
     *
     * @return score obtenu
     */
    public int getScore() {
        return score;
    }

    /**
     * Modifie le score obtenu.
     *
     * @param score nouveau score
     */
    public void setScore(int score) {
        this.score = score;
    }

    /**
     * Retourne le niveau atteint.
     *
     * @return niveau atteint
     */
    public int getLevel() {
        return level;
    }

    /**
     * Modifie le niveau atteint.
     *
     * @param level nouveau niveau
     */
    public void setLevel(int level) {
        this.level = level;
    }

    /**
     * Retourne la date et l'heure d'enregistrement du score.
     *
     * @return date et heure du score
     */
    public LocalDateTime getPlayedAt() {
        return playedAt;
    }

    /**
     * Modifie la date et l'heure d'enregistrement du score.
     *
     * @param playedAt date et heure du score
     */
    public void setPlayedAt(LocalDateTime playedAt) {
        this.playedAt = playedAt;
    }

    /**
     * Retourne l'utilisateur associé au score.
     *
     * @return utilisateur associé
     */
    public User getUser() {
        return user;
    }

    /**
     * Associe un utilisateur au score.
     *
     * @param user utilisateur associé au score
     */
    public void setUser(User user) {
        this.user = user;
    }
}