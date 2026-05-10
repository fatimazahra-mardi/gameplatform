package com.example.gameplatform.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;

/**
 * JwtService est un service responsable de la gestion des tokens JWT.
 *
 * JWT signifie JSON Web Token.
 * Il permet de transmettre de manière sécurisée les informations
 * de l'utilisateur connecté entre le frontend et le backend.
 *
 * Dans ce projet, le token contient :
 * - l'email de l'utilisateur
 * - son rôle
 * - la date de création du token
 * - la date d'expiration du token
 *
 * Ce service permet de :
 * - générer un token JWT après la connexion
 * - extraire l'email depuis un token
 * - extraire le rôle depuis un token
 * - lire les informations contenues dans un token
 */
@Service
public class JwtService {

    /**
     * Clé secrète utilisée pour signer le token JWT.
     *
     * La signature permet de vérifier que le token n'a pas été modifié.
     *
     * Ici, une clé est générée automatiquement avec l'algorithme HS256.
     * Dans une application réelle en production, il est préférable
     * de stocker cette clé dans un fichier de configuration sécurisé
     * ou dans une variable d'environnement.
     */
    private final Key SECRET_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    /**
     * Génère un token JWT pour un utilisateur connecté.
     *
     * Le token contient l'email de l'utilisateur comme sujet principal,
     * ainsi que son rôle sous forme de claim.
     *
     * Le token possède aussi :
     * - une date de création
     * - une date d'expiration
     * - une signature de sécurité
     *
     * Dans ce code, le token expire après 1 heure.
     *
     * @param email email de l'utilisateur connecté
     * @param role rôle de l'utilisateur, par exemple USER ou ADMIN
     * @return token JWT généré
     */
    public String generateToken(String email, String role) {
        return Jwts.builder()
                /*
                 * Le subject représente l'identité principale de l'utilisateur.
                 * Ici, nous utilisons l'email.
                 */
                .setSubject(email)

                /*
                 * Ajout du rôle dans le token.
                 *
                 * Cette information sera utilisée ensuite par JwtFilter
                 * pour donner les permissions à l'utilisateur.
                 */
                .claim("role", role)

                /*
                 * Date de création du token.
                 */
                .setIssuedAt(new Date())

                /*
                 * Date d'expiration du token.
                 *
                 * 1000 * 60 * 60 correspond à 1 heure.
                 */
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))

                /*
                 * Signature du token avec la clé secrète.
                 *
                 * Cette signature garantit que le token n'a pas été modifié.
                 */
                .signWith(SECRET_KEY)

                /*
                 * Construction finale du token sous forme de chaîne de caractères.
                 */
                .compact();
    }

    /**
     * Extrait l'email contenu dans le token JWT.
     *
     * L'email est stocké dans le subject du token.
     *
     * @param token token JWT reçu depuis la requête
     * @return email de l'utilisateur
     */
    public String extractEmail(String token) {
        return extractAllClaims(token).getSubject();
    }

    /**
     * Extrait le rôle contenu dans le token JWT.
     *
     * Le rôle est stocké dans un claim nommé "role".
     *
     * @param token token JWT reçu depuis la requête
     * @return rôle de l'utilisateur
     */
    public String extractRole(String token) {
        return extractAllClaims(token).get("role", String.class);
    }

    /**
     * Lit toutes les informations contenues dans le token JWT.
     *
     * Cette méthode vérifie aussi la signature du token avec la clé secrète.
     * Si le token est invalide, expiré ou modifié, une exception sera levée.
     *
     * @param token token JWT à analyser
     * @return ensemble des informations contenues dans le token
     */
    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                /*
                 * Définition de la clé utilisée pour vérifier la signature.
                 */
                .setSigningKey(SECRET_KEY)

                /*
                 * Construction du parser JWT.
                 */
                .build()

                /*
                 * Analyse du token signé.
                 */
                .parseClaimsJws(token)

                /*
                 * Récupération du contenu du token.
                 */
                .getBody();
    }
}