# Chapitre 15 — Les frameworks Java

Un **framework** est une « charpente » : il fournit la structure de l'application
(serveur web, accès base de données, sécurité, configuration...) et **appelle votre code**.
Vous écrivez surtout la **logique métier**.

> Bibliothèque : **vous** appelez son code. Framework : **il** appelle votre code
> (« inversion de contrôle »).

## Vue d'ensemble

| Framework              | Catégorie                    | Ce qu'il fait de mieux                                                                 | Dossier |
|------------------------|------------------------------|----------------------------------------------------------------------------------------|---------|
| **Spring / Spring Boot** | Web & microservices        | Le standard en entreprise pour les API REST, applications web et microservices.        | [01_spring_boot](01_spring_boot) |
| **Hibernate (JPA)**    | Base de données (ORM)        | Manipuler une base relationnelle avec des objets Java, sans écrire beaucoup de SQL.    | [02_hibernate_jpa](02_hibernate_jpa) |
| **Quarkus**            | Cloud-native & microservices | Démarrage très rapide, faible mémoire, pensé pour Kubernetes et la compilation native. | [03_quarkus](03_quarkus) |
| **Micronaut**          | Cloud & serverless           | Léger et rapide au démarrage, idéal pour microservices et fonctions serverless.        | [04_micronaut](04_micronaut) |
| **Jakarta EE**         | Entreprise                   | Les standards officiels (ex-Java EE) pour les grandes applications d'entreprise.       | [05_jakarta_ee](05_jakarta_ee) |
| **JavaFX**             | Interface de bureau          | Applications de bureau (fenêtres, boutons, graphiques).                                | [06_javafx](06_javafx) |
| **Vaadin**             | Interface web en Java        | Créer des interfaces web entièrement en Java, sans écrire de JavaScript.               | [07_vaadin](07_vaadin) |

## Le même projet fil rouge partout

Pour pouvoir **comparer** les frameworks, les projets web gèrent la même chose :
une **liste de tâches (Todo)** avec une API REST :

| Méthode HTTP | URL                 | Action                     |
|--------------|---------------------|----------------------------|
| `GET`        | `/api/taches`       | lister les tâches          |
| `GET`        | `/api/taches/{id}`  | lire une tâche             |
| `POST`       | `/api/taches`       | créer une tâche (JSON)     |
| `PUT`        | `/api/taches/{id}`  | modifier une tâche         |
| `DELETE`     | `/api/taches/{id}`  | supprimer une tâche        |

Tester une API (dans un terminal, ou avec Postman / Bruno / le client HTTP d'IntelliJ) :

```bash
curl http://localhost:8080/api/taches
curl -X POST http://localhost:8080/api/taches -H "Content-Type: application/json" -d '{"titre":"Apprendre Spring"}'
```

## Notions communes à connaître avant de commencer

- **HTTP / REST** : un client envoie une requête (méthode + URL + corps JSON), le serveur
  répond avec un code (`200 OK`, `201 Created`, `404 Not Found`, `400 Bad Request`...).
- **JSON** : le format d'échange ; le framework convertit automatiquement objets Java ⇄ JSON.
- **Injection de dépendances (DI)** : le framework crée vos objets et leur fournit leurs
  dépendances (voir le principe « D » de SOLID, chapitre 13).
- **Architecture en couches** : `Controller` (HTTP) → `Service` (métier) → `Repository` (données).
- **DTO** (*Data Transfer Object*) : objet (souvent un `record`) qui représente les données
  échangées avec le client, distinct de l'entité stockée en base.

## Ordre conseillé

1. **Spring Boot** (indispensable pour trouver un emploi)
2. **Hibernate / JPA** (utilisé par Spring Data JPA, Quarkus, Jakarta EE)
3. **Quarkus** ou **Micronaut** (cloud-native)
4. **Jakarta EE** (applications d'entreprise historiques, serveurs d'applications)
5. **JavaFX** / **Vaadin** selon que vous visez le bureau ou le web

## Versions utilisées

| Outil        | Version visée              |
|--------------|----------------------------|
| Java         | 25 (LTS)                   |
| Spring Boot  | 4.0.x (Spring Framework 7) |
| Hibernate    | 7.x                        |
| Quarkus      | 3.x                        |
| Micronaut    | 4.x                        |
| Jakarta EE   | 11                         |
| JavaFX       | 25                         |
| Vaadin       | 24.x                       |

> Les frameworks évoluent vite : vérifiez les dernières versions sur
> https://start.spring.io, https://code.quarkus.io, https://launch.micronaut.io,
> https://start.vaadin.com et https://central.sonatype.com
