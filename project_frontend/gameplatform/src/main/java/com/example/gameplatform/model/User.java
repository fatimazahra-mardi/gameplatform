package com.example.gameplatform.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * La classe User représente l'entité Utilisateur dans l'application.
 *
 * Elle contient les informations nécessaires pour gérer :
 * - l'identité de l'utilisateur
 * - son authentification
 * - son rôle
 * - l'état de vérification de son compte
 *
 * Chaque objet User correspond à une ligne dans la table "users".
 */
@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    /**
     * Identifiant unique de l'utilisateur.
     *
     * @Id indique que ce champ est la clé primaire.
     * @GeneratedValue(strategy = GenerationType.IDENTITY) signifie que
     * l'identifiant est généré automatiquement par la base de données.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nom d'utilisateur.
     *
     * Ce champ permet d'identifier l'utilisateur avec un nom affichable.
     */
    private String username;

    /**
     * Adresse email de l'utilisateur.
     *
     * @Column(unique = true) impose que chaque email soit unique
     * dans la base de données.
     *
     * Cela évite que deux utilisateurs aient le même email.
     */
    @Column(unique = true)
    private String email;

    /**
     * Mot de passe de l'utilisateur.
     *
     * Le mot de passe doit être chiffré avant d'être enregistré
     * dans la base de données, généralement avec BCryptPasswordEncoder.
     */
    private String password;

    /**
     * Rôle de l'utilisateur.
     *
     * @Enumerated(EnumType.STRING) permet de stocker le rôle sous forme
     * de texte dans la base de données, par exemple "USER" ou "ADMIN".
     *
     * Cette approche est plus lisible que le stockage sous forme de nombre.
     */
    @Enumerated(EnumType.STRING)
    private Role role;

    /**
     * Indique si le compte utilisateur est activé ou non.
     *
     * Par défaut, la valeur est false.
     * Cela signifie que le compte doit être vérifié avant de pouvoir
     * se connecter.
     */
    private boolean enabled = false;

    /**
     * Code de vérification envoyé à l'utilisateur.
     *
     * Ce code est utilisé pour vérifier l'adresse email après l'inscription.
     * Une fois le compte vérifié, ce champ peut être mis à null.
     */
    private String verificationCode;
}