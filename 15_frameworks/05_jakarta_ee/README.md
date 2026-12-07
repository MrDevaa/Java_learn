# 15.5 — Jakarta EE 11 : les standards de l'entreprise

**Jakarta EE** (anciennement Java EE, géré par la fondation Eclipse) n'est pas *un* framework mais
un **ensemble de spécifications** (des API standard). Plusieurs **serveurs d'applications** les
implémentent : **WildFly**, **GlassFish**, **Payara**, **Open Liberty**, **TomEE**.

> Avantage : le code n'est pas lié à un fournisseur. Le même `.war` tourne sur tous les serveurs
> compatibles. Spring, Quarkus et Micronaut réutilisent d'ailleurs beaucoup de ces API
> (`jakarta.persistence`, `jakarta.validation`, `jakarta.inject`...).

## Les spécifications principales

| Spécification               | Package                 | Rôle                                         |
|-----------------------------|-------------------------|----------------------------------------------|
| **Jakarta REST** (JAX-RS)   | `jakarta.ws.rs`         | API REST : `@Path`, `@GET`, `@POST`          |
| **CDI**                     | `jakarta.inject`, `jakarta.enterprise` | Injection de dépendances : `@Inject`, `@ApplicationScoped` |
| **Jakarta Persistence** (JPA) | `jakarta.persistence` | ORM (chapitre 15.2)                          |
| **Bean Validation**         | `jakarta.validation`    | `@NotBlank`, `@Size`, `@Email`...            |
| **JSON-B / JSON-P**         | `jakarta.json`          | Conversion objets ⇄ JSON                     |
| **Jakarta Data** (nouveau EE 11) | `jakarta.data`     | Repositories déclaratifs, comme Spring Data  |
| **Servlet**                 | `jakarta.servlet`       | La base de tout le web Java                  |
| **Jakarta Faces**           | `jakarta.faces`         | Interfaces web côté serveur                  |
| **Concurrency**             | `jakarta.enterprise.concurrent` | Threads gérés (threads virtuels en EE 11) |

## Les portées CDI (durée de vie des beans)

| Annotation             | Une instance par...          |
|------------------------|------------------------------|
| `@ApplicationScoped`   | application (≈ singleton)    |
| `@RequestScoped`       | requête HTTP                 |
| `@SessionScoped`       | session utilisateur          |
| `@Dependent` (défaut)  | point d'injection            |

## Le projet

Une API de tâches en **pur Jakarta EE** (aucune dépendance propriétaire). Le stockage est en
mémoire pour éviter de configurer une source de données sur le serveur.

```bash
mvn package      # produit target/todo-jakartaee.war
```

Déployer le `.war` sur un serveur compatible Jakarta EE 11, par exemple :

- **WildFly** : copier le `.war` dans `wildfly/standalone/deployments/` puis lancer `bin/standalone.sh`
- **GlassFish 8** : `asadmin deploy target/todo-jakartaee.war`

L'API est alors disponible sur `http://localhost:8080/todo-jakartaee/api/taches`.

Créer un projet : https://start.jakarta.ee
