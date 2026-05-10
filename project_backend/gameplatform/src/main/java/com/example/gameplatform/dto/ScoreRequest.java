package com.example.gameplatform.dto;

/**
 * ScoreRequest est un DTO utilisé pour recevoir les informations
 * d'un score envoyé par le frontend.
 *
 * Il permet de transporter les données nécessaires pour enregistrer
 * le score d'un utilisateur connecté.
 *
 * Ce DTO contient :
 * - le titre du jeu
 * - le score obtenu
 * - le niveau atteint
 */
public class ScoreRequest {

    /**
     * Titre du jeu concerné par le score.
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
     * Constructeur vide obligatoire pour permettre à Spring Boot
     * de convertir automatiquement les données JSON reçues
     * en objet Java.
     */
    public ScoreRequest() {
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
     * @return score de l'utilisateur
     */
    public int getScore() {
        return score;
    }

    /**
     * Modifie le score obtenu.
     *
     * @param score score de l'utilisateur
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
     * @param level niveau atteint
     */
    public void setLevel(int level) {
        this.level = level;
    }
}