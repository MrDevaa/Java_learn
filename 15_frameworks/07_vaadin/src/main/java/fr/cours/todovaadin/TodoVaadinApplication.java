package fr.cours.todovaadin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Application Spring Boot classique : Vaadin est configuré automatiquement. */
@SpringBootApplication
public class TodoVaadinApplication {

    public static void main(String[] args) {
        SpringApplication.run(TodoVaadinApplication.class, args);
    }
}
