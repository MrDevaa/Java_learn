package fr.cours.todo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Point d'entrée de l'application Spring Boot.
 *
 * <p>{@code @SpringBootApplication} regroupe trois annotations :
 * <ul>
 *   <li>{@code @Configuration} : cette classe peut déclarer des beans ;</li>
 *   <li>{@code @EnableAutoConfiguration} : Spring configure automatiquement ce qu'il trouve
 *       dans le classpath (Tomcat, Hibernate, H2, Jackson...) ;</li>
 *   <li>{@code @ComponentScan} : Spring cherche les {@code @Service}, {@code @RestController}...
 *       dans ce package et ses sous-packages.</li>
 * </ul>
 */
@SpringBootApplication
public class TodoApplication {

    public static void main(String[] args) {
        SpringApplication.run(TodoApplication.class, args);
    }
}
