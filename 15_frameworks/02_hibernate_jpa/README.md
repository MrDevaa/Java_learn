# 15.2 — Hibernate et JPA : la base de données avec des objets

## Le problème

Une base **relationnelle** stocke des **tables** et des **lignes** ; Java manipule des
**objets** reliés entre eux. Traduire l'un en l'autre à la main (JDBC + SQL) est long et répétitif.

## La solution : un ORM (*Object-Relational Mapping*)

- **JPA** (*Jakarta Persistence*) est la **norme** : des annotations (`@Entity`, `@Id`,
  `@OneToMany`...) et une API (`EntityManager`).
- **Hibernate** est l'**implémentation** la plus utilisée de cette norme (c'est elle
  qui tourne derrière Spring Data JPA et Quarkus).

| Java (objet)                         | Base de données (relationnel)      |
|--------------------------------------|------------------------------------|
| classe annotée `@Entity`             | table                              |
| attribut                             | colonne                            |
| objet                                | ligne                              |
| `@Id`                                | clé primaire                       |
| référence vers un autre objet (`@ManyToOne`) | clé étrangère              |
| `List<Livre>` (`@OneToMany`)         | relation 1-N (requête de jointure) |

## Les concepts clés

- **`EntityManagerFactory`** : créée UNE fois au démarrage (coûteuse), à partir de
  `META-INF/persistence.xml`.
- **`EntityManager`** : une « session de travail » avec la base, courte durée.
- **Transaction** : un groupe d'opérations tout-ou-rien (`begin` / `commit` / `rollback`).
- **Contexte de persistance** : l'EntityManager **suit** les entités chargées ;
  toute modification est automatiquement écrite au `commit` (*dirty checking*).
- **JPQL** : un langage de requête qui ressemble au SQL mais travaille sur les
  **classes** : `SELECT l FROM Livre l WHERE l.auteur.nom = :nom`.
- **Chargement `LAZY` / `EAGER`** : les relations sont chargées à la demande (`LAZY`, conseillé)
  ou immédiatement. Attention au **problème N+1** : utiliser `JOIN FETCH`.

## Le projet

Une bibliothèque : des **Auteurs** qui ont écrit plusieurs **Livres** (relation 1-N).
`Application.java` montre pas à pas : insertion, lecture, mise à jour automatique,
requêtes JPQL, jointures, agrégats, suppression en cascade.

```bash
mvn compile exec:java
```

Les requêtes SQL générées par Hibernate s'affichent dans la console : lisez-les,
c'est la meilleure façon de comprendre ce qu'il fait pour vous.
