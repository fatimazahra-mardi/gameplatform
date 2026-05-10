package com.example.gameplatform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * GameplatformApplication est la classe principale de l'application.
 *
 * C'est le point d'entrée du projet Spring Boot.
 * Lorsque l'application est lancée, la méthode main() est exécutée.
 *
 * L'annotation @SpringBootApplication est très importante, car elle regroupe
 * plusieurs annotations Spring :
 *
 * - @Configuration :
 *   indique que cette classe peut contenir des configurations Spring.
 *
 * - @EnableAutoConfiguration :
 *   permet à Spring Boot de configurer automatiquement l'application
 *   selon les dépendances présentes dans le projet.
 *
 * - @ComponentScan :
 *   permet à Spring de scanner automatiquement les classes du projet,
 *   comme les controllers, services, repositories et configurations.
 */
@SpringBootApplication
public class GameplatformApplication {

	/**
	 * Méthode principale de l'application.
	 *
	 * Elle lance le projet Spring Boot grâce à SpringApplication.run().
	 *
	 * À partir de cette méthode, Spring Boot démarre :
	 * - le serveur intégré, généralement Tomcat
	 * - la configuration de sécurité
	 * - les contrôleurs REST
	 * - les services
	 * - les repositories
	 * - la connexion à la base de données
	 *
	 * @param args arguments passés au démarrage de l'application
	 */
	public static void main(String[] args) {
		SpringApplication.run(GameplatformApplication.class, args);
	}

}