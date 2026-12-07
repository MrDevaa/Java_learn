package fr.cours.todo;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

/**
 * Active Jakarta REST et définit le préfixe commun de toutes les ressources : /api
 * (Il n'y a rien d'autre à écrire : le serveur découvre les classes @Path.)
 */
@ApplicationPath("/api")
public class TodoApplication extends Application {
}
