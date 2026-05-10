package com.example.gameplatform.model;

/**
 * Role est une énumération qui définit les rôles possibles
 * pour les utilisateurs de l'application.
 *
 * Une énumération permet de limiter les valeurs possibles.
 * Ici, un utilisateur peut avoir seulement deux rôles :
 * - USER
 * - ADMIN
 */
public enum Role {

    /**
     * Rôle standard attribué aux utilisateurs normaux.
     *
     * Un utilisateur avec ce rôle peut généralement :
     * - consulter les jeux
     * - jouer
     * - enregistrer ses scores
     * - consulter ses propres résultats
     */
    USER,

    /**
     * Rôle administrateur.
     *
     * Un administrateur possède plus de permissions.
     * Il peut par exemple :
     * - ajouter un jeu
     * - modifier un jeu
     * - supprimer un jeu
     * - gérer certaines parties de l'application
     */
    ADMIN
}