package fr.cours.todofx;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 * Une tâche dont les attributs sont des PROPRIÉTÉS OBSERVABLES :
 * l'interface graphique est prévenue automatiquement de chaque changement.
 *
 * <p>Convention JavaFX pour une propriété "titre" :
 * getTitre(), setTitre(...), titreProperty().
 */
public class Tache {

    private final StringProperty titre = new SimpleStringProperty();
    private final BooleanProperty terminee = new SimpleBooleanProperty(false);

    public Tache(String titre) {
        this.titre.set(titre);
    }

    public String getTitre()                { return titre.get(); }
    public void setTitre(String valeur)     { titre.set(valeur); }
    public StringProperty titreProperty()   { return titre; }

    public boolean isTerminee()             { return terminee.get(); }
    public void setTerminee(boolean valeur) { terminee.set(valeur); }
    public BooleanProperty termineeProperty() { return terminee; }
}
