# 15.3 — Quarkus : Java « supersonique et subatomique » pour le cloud

**Quarkus** (Red Hat) est conçu pour les conteneurs et Kubernetes :

- **démarrage en quelques dizaines de millisecondes** et **faible mémoire** : une grande partie
  du travail (scan des annotations, configuration) est faite **à la compilation**, pas au démarrage ;
- **compilation native** avec GraalVM (`mvn package -Dnative`) : un exécutable sans JVM ;
- **mode dev** (`mvn quarkus:dev`) : rechargement à chaud à chaque sauvegarde + **Dev UI**
  (http://localhost:8080/q/dev-ui) + **Dev Services** (démarre une base de données automatiquement
  dans Docker si besoin) ;
- basé sur les **standards** : Jakarta REST, CDI, JPA (Hibernate), MicroProfile.

## Comparaison avec Spring Boot

| Spring Boot                         | Quarkus                                      |
|-------------------------------------|----------------------------------------------|
| `@RestController`                   | `@Path` (Jakarta REST)                       |
| `@GetMapping("/{id}")`              | `@GET @Path("/{id}")`                        |
| `@PathVariable`                     | `@PathParam` (ou rien, avec Quarkus REST)    |
| `@Service` / `@Component`           | `@ApplicationScoped` (CDI)                   |
| `@Autowired` / constructeur         | `@Inject` / constructeur                     |
| Spring Data `JpaRepository`         | **Panache** (`PanacheEntity`, `PanacheRepository`) |
| `application.properties`            | `application.properties` (même principe)    |

## Hibernate avec Panache

Panache simplifie Hibernate : l'entité hérite de `PanacheEntity` (qui fournit déjà l'`id`)
et dispose de méthodes statiques `findAll()`, `findById()`, `persist()`, `list("terminee", false)`...
C'est le pattern **Active Record**. (Le pattern **Repository**, comme Spring Data, est aussi disponible.)

## Lancer

```bash
mvn quarkus:dev          # mode développement (rechargement à chaud)
mvn test                 # tests avec REST Assured
mvn package              # jar classique dans target/quarkus-app/
mvn package -Dnative     # exécutable natif (GraalVM ou Docker requis)
```

Même API que le projet Spring Boot : `GET/POST /api/taches`, `PUT /api/taches/{id}/terminer`...

Créer un projet : https://code.quarkus.io ou `quarkus create app`
