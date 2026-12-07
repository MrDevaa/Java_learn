# 15.4 — Micronaut : microservices et serverless légers

**Micronaut** (Object Computing / Oracle) résout l'injection de dépendances **à la compilation**,
grâce à des *annotation processors* :

- **pas de réflexion** ni de proxy générés au démarrage → démarrage quasi instantané,
  mémoire réduite : parfait pour les **fonctions serverless** (AWS Lambda, Azure Functions)
  où chaque milliseconde de démarrage compte ;
- erreurs d'injection détectées **dès la compilation** (et non au lancement) ;
- compatible **GraalVM native image** ;
- client HTTP **déclaratif** : on écrit une interface annotée, Micronaut génère le client.

## Comparaison rapide

| Concept              | Spring Boot          | Micronaut                         |
|----------------------|----------------------|-----------------------------------|
| Contrôleur REST      | `@RestController`    | `@Controller`                     |
| Route GET            | `@GetMapping`        | `@Get`                            |
| Bean singleton       | `@Service`           | `@Singleton`                      |
| Sérialisation JSON   | Jackson (réflexion)  | Micronaut Serde (`@Serdeable`, généré à la compilation) |
| Injection            | à l'exécution        | **à la compilation**              |

## Le projet

Une API de tâches **sans base de données** (stockage en mémoire, thread-safe) pour se concentrer
sur ce qui est propre à Micronaut : contrôleur, injection, `@Serdeable`, validation,
gestion d'erreur, **client HTTP déclaratif** utilisé dans les tests.

```bash
mvn mn:run        # lance l'application sur http://localhost:8080
mvn test
```

Créer un projet : https://launch.micronaut.io ou `mn create-app`
