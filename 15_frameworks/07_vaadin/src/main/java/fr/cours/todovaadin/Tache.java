package fr.cours.todovaadin;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

/**
 * Une tâche. Classe mutable avec getters/setters : c'est ce qu'attend le
 * Binder de Vaadin pour lier les champs d'un formulaire aux attributs.
 */
public class Tache {

    private Long id;

    @NotBlank(message = "Le titre est obligatoire")
    @Size(max = 100, message = "100 caractères maximum")
    private String titre = "";

    private LocalDate echeance;

    private boolean terminee;

    public Long getId()                     { return id; }
    void setId(Long id)                     { this.id = id; }          // réservé au service

    public String getTitre()                { return titre; }
    public void setTitre(String titre)      { this.titre = titre; }

    public LocalDate getEcheance()          { return echeance; }
    public void setEcheance(LocalDate d)    { this.echeance = d; }

    public boolean isTerminee()             { return terminee; }
    public void setTerminee(boolean valeur) { this.terminee = valeur; }

    public boolean estEnRetard() {
        return !terminee && echeance != null && echeance.isBefore(LocalDate.now());
    }
}
