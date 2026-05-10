package com.example.gameplatform.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * La classe Game représente l'entité Jeu dans l'application.
 *
 * Une entité est une classe Java liée à une table dans la base de données.
 * Grâce à l'annotation @Entity, Spring Data JPA comprend que cette classe
 * doit être persistée dans la base de données.
 *
 * Chaque objet Game correspond à une ligne dans la table "games".
 */
@Entity
@Table(name = "games")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Game {

    /**
     * Identifiant unique du jeu.
     *
     * @Id indique que cet attribut est la clé primaire de la table.
     * @GeneratedValue avec GenerationType.IDENTITY signifie que la valeur
     * de l'id est générée automatiquement par la base de données.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Titre du jeu.
     */
    private String title;

    /**
     * Description du jeu.
     *
     * Elle permet de donner plus d'informations sur le contenu
     * ou le principe du jeu.
     */
    private String description;

    /**
     * Catégorie du jeu.
     *
     * Exemple : action, aventure, puzzle, sport, stratégie, etc.
     */
    private String category;

    /**
     * URL de l'image du jeu.
     *
     * @Lob indique que ce champ peut contenir une grande quantité de texte.
     * @Column(columnDefinition = "TEXT") précise que ce champ sera stocké
     * sous forme de texte long dans la base de données.
     */
    @Lob
    @Column(columnDefinition = "TEXT")
    private String imageUrl;

    /**
     * URL permettant de lancer ou d'accéder au jeu.
     */
    private String playUrl;
}