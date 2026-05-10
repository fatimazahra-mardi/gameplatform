package com.example.gameplatform.dto;

import lombok.Data;

/**
 * LoginRequest est un DTO utilisé pour recevoir les informations
 * de connexion envoyées par l'utilisateur.
 *
 * DTO signifie Data Transfer Object.
 * Il sert à transporter les données entre le frontend et le backend,
 * sans exposer directement toute l'entité User.
 *
 * Dans ce cas, le frontend envoie :
 * - l'email de l'utilisateur
 * - le mot de passe de l'utilisateur
 */
@Data
public class LoginRequest {

    /**
     * Email utilisé comme identifiant de connexion.
     */
    private String email;

    /**
     * Mot de passe saisi par l'utilisateur.
     *
     * Ce mot de passe sera comparé avec le mot de passe chiffré
     * enregistré dans la base de données.
     */
    private String password;
}