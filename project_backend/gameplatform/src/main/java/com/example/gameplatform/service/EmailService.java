package com.example.gameplatform.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

/**
 * EmailService est un service responsable de l'envoi des emails.
 *
 * Dans ce projet, il est utilisé principalement pour envoyer
 * le code de vérification à l'utilisateur après son inscription.
 *
 * L'annotation @Service indique à Spring que cette classe contient
 * une logique métier et qu'elle peut être injectée dans d'autres classes.
 */
@Service
public class EmailService {

    /**
     * JavaMailSender est l'outil fourni par Spring pour envoyer des emails.
     */
    private final JavaMailSender mailSender;

    /**
     * Constructeur utilisé pour injecter JavaMailSender.
     *
     * @param mailSender objet permettant d'envoyer des emails
     */
    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    /**
     * Envoie un code de vérification à l'adresse email de l'utilisateur.
     *
     * Cette méthode crée un message simple contenant :
     * - le destinataire
     * - le sujet
     * - le contenu du message
     *
     * @param toEmail adresse email du destinataire
     * @param code code de vérification envoyé à l'utilisateur
     */
    public void sendVerificationCode(String toEmail, String code) {

        /*
         * Création d'un message email simple.
         */
        SimpleMailMessage message = new SimpleMailMessage();

        /*
         * Définition du destinataire de l'email.
         */
        message.setTo(toEmail);

        /*
         * Définition du sujet de l'email.
         */
        message.setSubject("GamePlatform - Code de vérification");

        /*
         * Définition du contenu de l'email.
         *
         * Le message contient le code que l'utilisateur doit saisir
         * pour activer son compte.
         */
        message.setText(
                "Bonjour,\n\n" +
                        "Votre code de vérification est : " + code + "\n\n" +
                        "Entrez ce code dans l'application pour activer votre compte.\n\n" +
                        "Merci,\n" +
                        "GamePlatform"
        );

        /*
         * Envoi de l'email.
         */
        mailSender.send(message);
    }
}