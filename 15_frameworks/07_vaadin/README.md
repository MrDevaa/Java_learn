# 15.7 — Vaadin : des interfaces web écrites en Java

**Vaadin Flow** permet de construire une application web **complète en Java**, sans écrire
de HTML ni de JavaScript : on assemble des composants (`Button`, `TextField`, `Grid`...)
comme en JavaFX, et Vaadin s'occupe d'afficher le résultat dans le navigateur et de
synchroniser le serveur et la page.

- idéal pour les **applications de gestion** (back-office, tableaux de bord, formulaires) ;
- s'intègre avec **Spring Boot** : les vues peuvent recevoir des `@Service` par injection ;
- composants riches : `Grid` (tableau triable/filtrable), `Binder` (formulaires + validation),
  notifications, dialogues, graphiques...

## Comparaison JavaFX / Vaadin

| JavaFX (bureau)                 | Vaadin (navigateur)                    |
|---------------------------------|----------------------------------------|
| `Application` + `Stage`         | classe annotée `@Route("")`            |
| `VBox` / `HBox`                 | `VerticalLayout` / `HorizontalLayout`  |
| `ListView` / `TableView`        | `Grid`                                 |
| `button.setOnAction(e -> ...)`  | `button.addClickListener(e -> ...)`    |
| propriétés + binding            | `Binder` pour les formulaires          |

## Le projet

Une page « Gestion des tâches » : formulaire d'ajout validé, tableau `Grid` avec case
à cocher et bouton de suppression, compteur, notifications. Le **service** est un
bean Spring injecté dans la vue (même architecture en couches que le chapitre 15.1).

```bash
mvn spring-boot:run
# puis ouvrir http://localhost:8080
```

> Le premier lancement télécharge les outils front-end (Node.js) : il est plus long, c'est normal.

> Version : ce projet utilise **Vaadin 24** avec **Spring Boot 3.5**. Vaadin suit Spring Boot
> avec un léger décalage : passez à Vaadin 25 / Spring Boot 4 en changeant les deux versions
> du `pom.xml` dès que vous le souhaitez.

Créer un projet : https://start.vaadin.com
