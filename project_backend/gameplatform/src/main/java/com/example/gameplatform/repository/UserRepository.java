package com.example.gameplatform.repository;

import com.example.gameplatform.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * UserRepository est l'interface responsable de l'accès aux données
 * de l'entité User.
 *
 * Elle permet de rechercher, sauvegarder, modifier et supprimer
 * les utilisateurs dans la base de données.
 *
 * Grâce à JpaRepository, plusieurs méthodes sont disponibles automatiquement :
 * - save()
 * - findAll()
 * - findById()
 * - deleteById()
 */
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Recherche un utilisateur à partir de son adresse email.
     *
     * Cette méthode est principalement utilisée pour :
     * - vérifier si un email existe déjà lors de l'inscription
     * - connecter un utilisateur
     * - retrouver le profil de l'utilisateur connecté
     *
     * Optional est utilisé pour éviter les erreurs si aucun utilisateur
     * n'est trouvé avec cet email.
     *
     * @param email adresse email de l'utilisateur
     * @return un Optional contenant l'utilisateur trouvé, ou vide sinon
     */
    Optional<User> findByEmail(String email);

    /**
     * Recherche un utilisateur à partir de son nom d'utilisateur.
     *
     * Cette méthode peut être utilisée pour vérifier l'unicité du username
     * ou pour retrouver un utilisateur par son nom.
     *
     * @param username nom d'utilisateur recherché
     * @return un Optional contenant l'utilisateur trouvé, ou vide sinon
     */
    Optional<User> findByUsername(String username);
}