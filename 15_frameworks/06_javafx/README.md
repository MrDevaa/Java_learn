# 15.6 — JavaFX : applications de bureau

**JavaFX** permet de créer des applications **de bureau** (Windows, macOS, Linux) avec fenêtres,
boutons, listes, graphiques, animations, style CSS. Il est développé par **OpenJFX** et livré à part
du JDK (on l'ajoute comme dépendance Maven).

## Le vocabulaire : un théâtre

| Concept     | Classe                   | Analogie                                   |
|-------------|--------------------------|--------------------------------------------|
| Application | `javafx.application.Application` | le spectacle (méthode `start`)     |
| Stage       | `Stage`                  | la **fenêtre**                             |
| Scene       | `Scene`                  | le **contenu** de la fenêtre               |
| Node        | `Button`, `Label`, `ListView`... | les **acteurs** (composants)       |
| Layout      | `VBox`, `HBox`, `BorderPane`, `GridPane` | la **mise en scène** (disposition) |

## Les propriétés et le binding

JavaFX repose sur des **propriétés observables** (`StringProperty`, `BooleanProperty`...)
et des **listes observables** (`ObservableList`). Quand une donnée change, l'interface
**se met à jour toute seule** :

```java
label.textProperty().bind(Bindings.size(taches).asString("%d tâche(s)"));
```

## Architecture du projet : MVC

```
fr.cours.todofx
├── TodoFxApplication.java   démarre l'application (crée la fenêtre)
├── Tache.java               MODÈLE : une tâche avec des propriétés observables
├── TacheModele.java         MODÈLE : la liste des tâches + règles métier
├── TacheVue.java            VUE : construit les composants graphiques
└── TacheControleur.java     CONTRÔLEUR : relie les actions de la vue au modèle
```

La vue peut aussi être décrite en **FXML** (XML) et dessinée à la souris avec **Scene Builder**.
Ici elle est écrite en Java pour que tout soit lisible au même endroit.

## Lancer

```bash
mvn javafx:run
```

> Applications web en Java ? Voir **Vaadin** (chapitre 15.7).
