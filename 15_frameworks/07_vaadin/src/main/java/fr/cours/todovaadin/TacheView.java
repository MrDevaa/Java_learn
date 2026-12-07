package fr.cours.todovaadin;

import com.vaadin.flow.component.Key;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.BeanValidationBinder;
import com.vaadin.flow.data.binder.ValidationException;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

/**
 * La page principale, accessible sur "/".
 *
 * <p>{@code @Route("")} : Vaadin associe cette classe à une URL.
 * <p>Le TacheService est INJECTÉ par Spring dans le constructeur.
 *
 * <p>Tout le code s'exécute sur le SERVEUR ; Vaadin met à jour le navigateur.
 */
@Route("")
@PageTitle("Mes tâches — Vaadin")
public class TacheView extends VerticalLayout {

    private final TacheService service;

    private final Grid<Tache> grille = new Grid<>(Tache.class, false);
    private final TextField champTitre = new TextField("Titre");
    private final DatePicker champEcheance = new DatePicker("Échéance");
    private final Button boutonAjouter = new Button("Ajouter", VaadinIcon.PLUS.create());
    private final Span compteur = new Span();

    /** Binder : relie les champs du formulaire aux attributs de Tache + validation @NotBlank. */
    private final BeanValidationBinder<Tache> binder = new BeanValidationBinder<>(Tache.class);

    public TacheView(TacheService service) {
        this.service = service;

        configurerFormulaire();
        configurerGrille();

        HorizontalLayout formulaire = new HorizontalLayout(champTitre, champEcheance, boutonAjouter);
        formulaire.setDefaultVerticalComponentAlignment(FlexComponent.Alignment.BASELINE);

        add(new H2("Gestion des tâches"), formulaire, grille, compteur);
        setMaxWidth("900px");
        rafraichir();
    }

    private void configurerFormulaire() {
        champTitre.setWidth("400px");
        binder.forField(champTitre).bind("titre");
        binder.forField(champEcheance).bind("echeance");
        binder.readBean(new Tache());                 // formulaire vide au départ

        boutonAjouter.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        boutonAjouter.addClickShortcut(Key.ENTER);
        boutonAjouter.addClickListener(evenement -> ajouter());
    }

    private void configurerGrille() {
        grille.addComponentColumn(this::caseACocher).setHeader("Fait").setAutoWidth(true).setFlexGrow(0);
        grille.addColumn(Tache::getTitre).setHeader("Titre").setSortable(true);
        grille.addColumn(Tache::getEcheance).setHeader("Échéance").setSortable(true);
        grille.addComponentColumn(this::badgeStatut).setHeader("Statut");
        grille.addComponentColumn(this::boutonSupprimer).setAutoWidth(true).setFlexGrow(0);
    }

    private void ajouter() {
        Tache nouvelle = new Tache();
        try {
            binder.writeBean(nouvelle);              // copie + validation des champs
        } catch (ValidationException e) {
            Notification.show("Formulaire invalide : vérifiez les champs en rouge");
            return;
        }
        service.enregistrer(nouvelle);
        binder.readBean(new Tache());                // vide le formulaire
        Notification.show("Tâche « " + nouvelle.getTitre() + " » ajoutée");
        rafraichir();
        champTitre.focus();
    }

    private Checkbox caseACocher(Tache tache) {
        Checkbox caseFait = new Checkbox(tache.isTerminee());
        caseFait.addValueChangeListener(evenement -> {
            tache.setTerminee(evenement.getValue());
            service.enregistrer(tache);
            rafraichir();
        });
        return caseFait;
    }

    private Span badgeStatut(Tache tache) {
        String texte = tache.isTerminee() ? "Terminée" : tache.estEnRetard() ? "En retard" : "À faire";
        Span badge = new Span(texte);
        badge.getElement().getThemeList().add(
                tache.isTerminee() ? "badge success" : tache.estEnRetard() ? "badge error" : "badge");
        return badge;
    }

    private Button boutonSupprimer(Tache tache) {
        Button bouton = new Button(VaadinIcon.TRASH.create(), evenement -> {
            service.supprimer(tache);
            rafraichir();
        });
        bouton.addThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_TERTIARY);
        return bouton;
    }

    private void rafraichir() {
        grille.setItems(service.lister());
        compteur.setText(service.nombreRestantes() + " tâche(s) restante(s)");
    }
}
