package fr.cours.todofx;

import javafx.beans.Observable;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.IntegerBinding;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * Le MODÈLE : les données et les règles métier, sans aucun composant graphique.
 * (On pourrait le tester sans afficher de fenêtre.)
 */
public class TacheModele {

    /**
     * Liste observable. L'"extracteur" demande à la liste de signaler aussi les
     * changements de la propriété "terminee" de chaque tâche (pas seulement les ajouts/retraits).
     */
    private final ObservableList<Tache> taches =
            FXCollections.observableArrayList(tache -> new Observable[]{tache.termineeProperty()});

    private final IntegerBinding nombreRestantes = Bindings.createIntegerBinding(
            () -> (int) taches.stream().filter(t -> !t.isTerminee()).count(),
            taches);

    public TacheModele() {
        ajouter("Installer le JDK 25");
        ajouter("Découvrir JavaFX");
    }

    public void ajouter(String titre) {
        if (titre == null || titre.isBlank()) {
            throw new IllegalArgumentException("Le titre ne peut pas être vide");
        }
        taches.add(new Tache(titre.strip()));
    }

    public void supprimer(Tache tache) {
        taches.remove(tache);
    }

    public void supprimerTerminees() {
        taches.removeIf(Tache::isTerminee);
    }

    public ObservableList<Tache> getTaches() {
        return taches;
    }

    public IntegerBinding nombreRestantesBinding() {
        return nombreRestantes;
    }
}
