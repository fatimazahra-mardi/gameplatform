package com.example.gameplatform.service;

import com.example.gameplatform.dto.ScoreRequest;
import com.example.gameplatform.model.Score;
import com.example.gameplatform.model.User;
import com.example.gameplatform.repository.ScoreRepository;
import com.example.gameplatform.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * ScoreService est le service responsable de la logique métier liée aux scores.
 *
 * Il permet de :
 * - enregistrer un score
 * - récupérer les scores de l'utilisateur connecté
 * - récupérer les meilleurs scores personnels
 * - afficher le leaderboard global d'un jeu
 */
@Service
public class ScoreService {

    /**
     * Repository utilisé pour gérer les scores dans la base de données.
     */
    private final ScoreRepository scoreRepository;

    /**
     * Repository utilisé pour rechercher l'utilisateur connecté.
     */
    private final UserRepository userRepository;

    /**
     * Constructeur utilisé pour injecter les repositories nécessaires.
     *
     * @param scoreRepository repository de gestion des scores
     * @param userRepository repository de gestion des utilisateurs
     */
    public ScoreService(ScoreRepository scoreRepository, UserRepository userRepository) {
        this.scoreRepository = scoreRepository;
        this.userRepository = userRepository;
    }

    /**
     * Recherche l'utilisateur connecté à partir d'un identifiant.
     *
     * L'identifiant peut être un email ou un username.
     * Cette méthode est utile car authentication.getName() peut retourner
     * l'identité principale de l'utilisateur selon la configuration de sécurité.
     *
     * @param identifier email ou nom d'utilisateur de l'utilisateur connecté
     * @return l'utilisateur trouvé
     */
    private User findConnectedUser(String identifier) {
        return userRepository.findByEmail(identifier)
                .or(() -> userRepository.findByUsername(identifier))
                .orElseThrow(() -> new RuntimeException("User not found: " + identifier));
    }

    /**
     * Enregistre le score d'un utilisateur connecté.
     *
     * La méthode récupère d'abord l'utilisateur connecté.
     * Ensuite, elle crée un objet Score à partir des données reçues
     * dans ScoreRequest.
     * Enfin, elle sauvegarde le score dans la base de données.
     *
     * @param request objet contenant le titre du jeu, le score et le niveau
     * @param identifier identifiant de l'utilisateur connecté
     * @return le score enregistré
     */
    public Score saveScore(ScoreRequest request, String identifier) {
        User user = findConnectedUser(identifier);

        Score score = new Score();

        /*
         * Remplissage des informations du score.
         */
        score.setGameTitle(request.getGameTitle());
        score.setScore(request.getScore());
        score.setLevel(request.getLevel());

        /*
         * Enregistrement automatique de la date et de l'heure du score.
         */
        score.setPlayedAt(LocalDateTime.now());

        /*
         * Association du score à l'utilisateur connecté.
         */
        score.setUser(user);

        /*
         * Sauvegarde du score dans la base de données.
         */
        return scoreRepository.save(score);
    }

    /**
     * Récupère l'historique des scores de l'utilisateur connecté.
     *
     * Les scores sont retournés du plus récent au plus ancien.
     *
     * @param identifier identifiant de l'utilisateur connecté
     * @return liste des scores de l'utilisateur
     */
    public List<Score> getMyScores(String identifier) {
        User user = findConnectedUser(identifier);

        return scoreRepository.findByUserOrderByPlayedAtDesc(user);
    }

    /**
     * Récupère les 5 meilleurs scores de l'utilisateur connecté.
     *
     * Les scores sont triés du plus grand au plus petit.
     *
     * @param identifier identifiant de l'utilisateur connecté
     * @return liste des meilleurs scores de l'utilisateur
     */
    public List<Score> getMyBestScores(String identifier) {
        User user = findConnectedUser(identifier);

        return scoreRepository.findTop5ByUserOrderByScoreDesc(user);
    }

    /**
     * Récupère le classement global d'un jeu.
     *
     * Cette méthode retourne les 10 meilleurs scores pour un jeu donné.
     *
     * @param gameTitle titre du jeu
     * @return liste des meilleurs scores du jeu
     */
    public List<Score> getLeaderboard(String gameTitle) {
        return scoreRepository.findTop10ByGameTitleOrderByScoreDesc(gameTitle);
    }
}