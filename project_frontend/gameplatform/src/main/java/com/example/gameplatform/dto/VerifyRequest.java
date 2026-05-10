package com.example.gameplatform.dto;

/**
 * VerifyRequest est un DTO utilisé pour recevoir les informations
 * nécessaires à la vérification de l'adresse email.
 *
 * Lorsqu'un utilisateur s'inscrit, un code de vérification est généré.
 * Ce DTO permet au frontend d'envoyer l'email et le code au backend
 * afin d'activer le compte utilisateur.
 */
public class VerifyRequest {

    /**
     * Email de l'utilisateur qui souhaite vérifier son compte.
     */
    private String email;

    /**
     * Code de vérification envoyé à l'utilisateur.
     */
    private String code;

    /**
     * Constructeur vide obligatoire pour permettre à Spring Boot
     * de convertir automatiquement une requête JSON en objet Java.
     */
    public VerifyRequest() {
    }

    /**
     * Constructeur avec paramètres.
     *
     * Il permet de créer directement un objet VerifyRequest
     * avec un email et un code.
     *
     * @param email email de l'utilisateur
     * @param code code de vérification
     */
    public VerifyRequest(String email, String code) {
        this.email = email;
        this.code = code;
    }

    /**
     * Retourne l'email de l'utilisateur.
     *
     * @return email de l'utilisateur
     */
    public String getEmail() {
        return email;
    }

    /**
     * Retourne le code de vérification.
     *
     * @return code de vérification
     */
    public String getCode() {
        return code;
    }

    /**
     * Modifie l'email de l'utilisateur.
     *
     * @param email email de l'utilisateur
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Modifie le code de vérification.
     *
     * @param code code de vérification
     */
    public void setCode(String code) {
        this.code = code;
    }
}