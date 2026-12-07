# 15.1 — Spring Boot : une API REST complète

**Spring** est le framework Java le plus utilisé en entreprise. **Spring Boot** le rend
simple à démarrer : configuration automatique, serveur web (Tomcat) intégré, un seul `.jar`.

## Ce que ce projet montre

| Notion                          | Où la voir                                   |
|---------------------------------|----------------------------------------------|
| Point d'entrée `@SpringBootApplication` | `TodoApplication.java`               |
| Entité JPA (table en base)      | `tache/Tache.java`                           |
| Repository Spring Data          | `tache/TacheRepository.java`                 |
| DTO avec validation             | `tache/TacheRequest.java`, `TacheResponse.java` |
| Service métier + transactions   | `tache/TacheService.java`                    |
| Contrôleur REST                 | `tache/TacheController.java`                 |
| Gestion globale des erreurs     | `erreur/GestionnaireErreurs.java`            |
| Configuration                   | `src/main/resources/application.properties`  |
| Tests                           | `src/test/java/...`                          |

## Organisation : par fonctionnalité (« package by feature »)

```
fr.cours.todo
├── TodoApplication.java          démarre l'application
├── tache/                        tout ce qui concerne les tâches
│   ├── Tache.java                @Entity
│   ├── Priorite.java             enum
│   ├── TacheRepository.java      interface (Spring génère l'implémentation !)
│   ├── TacheRequest.java         record : ce que le client ENVOIE
│   ├── TacheResponse.java        record : ce que le client REÇOIT
│   ├── TacheService.java         @Service : règles métier
│   ├── TacheController.java      @RestController : routes HTTP
│   └── TacheIntrouvableException.java
└── erreur/
    └── GestionnaireErreurs.java  @RestControllerAdvice : erreurs -> JSON propre
```

## Les annotations essentielles

| Annotation                   | Rôle                                                                 |
|------------------------------|----------------------------------------------------------------------|
| `@SpringBootApplication`     | active la configuration automatique et le scan des composants         |
| `@RestController`            | classe qui répond aux requêtes HTTP en JSON                           |
| `@RequestMapping("/api/x")`  | préfixe d'URL commun                                                  |
| `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping` | une route par méthode HTTP          |
| `@PathVariable`              | lit `{id}` dans l'URL                                                 |
| `@RequestBody`               | convertit le JSON reçu en objet Java                                  |
| `@Valid`                     | déclenche la validation (`@NotBlank`, `@Size`...)                     |
| `@Service`, `@Repository`, `@Component` | « Spring, crée et gère cet objet (un *bean*) »             |
| `@Transactional`             | la méthode s'exécute dans une transaction de base de données          |
| `@Entity`, `@Id`, `@GeneratedValue` | JPA : la classe correspond à une table                         |

L'**injection de dépendances** se fait **par le constructeur** : Spring voit que
`TacheController` a besoin d'un `TacheService` et le lui fournit. Pas de `new` !

## Lancer

```bash
mvn spring-boot:run
# puis : http://localhost:8080/api/taches
# console de la base H2 : http://localhost:8080/h2-console  (JDBC URL : jdbc:h2:mem:todo)
mvn test
```

Exemples de requêtes :

```bash
curl -X POST localhost:8080/api/taches -H "Content-Type: application/json" \
     -d '{"titre":"Apprendre Spring Boot","priorite":"HAUTE"}'
curl localhost:8080/api/taches
curl localhost:8080/api/taches?terminee=false
curl -X PUT localhost:8080/api/taches/1/terminer
curl -X POST localhost:8080/api/taches -H "Content-Type: application/json" -d '{"titre":""}'   # -> 400
curl localhost:8080/api/taches/999                                                            # -> 404
```

## Aller plus loin

- **Spring Security** (authentification, JWT), **Spring Data JPA** avec PostgreSQL,
  **Flyway** (migrations de schéma), **Spring Boot Actuator** (santé, métriques),
  **springdoc-openapi** (documentation Swagger), **Testcontainers** (tests avec une vraie base).
- Threads virtuels : `spring.threads.virtual.enabled=true` (déjà activé ici).
- Créer un nouveau projet : https://start.spring.io
