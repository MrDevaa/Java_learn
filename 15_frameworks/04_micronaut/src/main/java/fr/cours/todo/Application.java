package fr.cours.todo;

import io.micronaut.runtime.Micronaut;

/** Point d'entrée : démarre le serveur HTTP Netty. */
public class Application {

    public static void main(String[] args) {
        Micronaut.run(Application.class, args);
    }
}
