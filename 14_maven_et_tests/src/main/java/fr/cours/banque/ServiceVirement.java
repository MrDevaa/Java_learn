package fr.cours.banque;

import java.util.Locale;

/**
 * Effectue des virements entre comptes et prévient les titulaires.
 * Le Notificateur est injecté par le constructeur (inversion des dépendances).
 */
public class ServiceVirement {

    private final Notificateur notificateur;

    public ServiceVirement(Notificateur notificateur) {
        this.notificateur = notificateur;
    }

    public void virer(Compte source, Compte destination, double montant) {
        if (source == destination) {
            throw new IllegalArgumentException("Impossible de virer vers le même compte");
        }
        source.retirer(montant);          // lève une exception si le solde est insuffisant
        destination.deposer(montant);

        notificateur.notifier(source.getTitulaire(), String.format(Locale.FRANCE, "Virement envoyé : %.2f €", montant));
        notificateur.notifier(destination.getTitulaire(), String.format(Locale.FRANCE, "Virement reçu : %.2f €", montant));
    }
}
