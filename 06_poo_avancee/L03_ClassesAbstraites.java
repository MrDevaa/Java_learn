/*
 * =============================================================================
 *  CHAPITRE 6.3 — L'ABSTRACTION : CLASSES ET MÉTHODES ABSTRAITES
 * =============================================================================
 *
 *  ABSTRACTION = montrer CE QUE fait un objet, cacher COMMENT il le fait.
 *
 *  Une CLASSE ABSTRAITE (abstract class) :
 *    - ne peut PAS être instanciée avec new
 *    - peut contenir des méthodes ABSTRAITES (sans corps) que les sous-classes
 *      concrètes sont OBLIGÉES d'implémenter
 *    - peut aussi contenir des attributs, des constructeurs et des méthodes
 *      normales (concrètes) partagées
 *
 *      abstract class Vehicule {
 *          abstract double coutParKm();        // pas de corps : juste un ;
 *          void afficher() { ... }             // méthode concrète
 *      }
 *
 *  Quand l'utiliser ? Quand plusieurs classes partagent du CODE et un
 *  CONTRAT commun, mais que la classe parent n'a pas de sens toute seule
 *  (un "Véhicule" en général n'existe pas, une Voiture oui).
 *
 *  Patron "méthode modèle" (template method) : la classe abstraite définit
 *  l'algorithme général, les sous-classes remplissent les étapes.
 */

public class L03_ClassesAbstraites {

    public static void main(String[] args) {
        // Vehicule v = new Vehicule("?");      // ERREUR : Vehicule est abstraite

        Vehicule[] flotte = {
            new Voiture("Peugeot 208", 5.5, 1.85),
            new VoitureElectrique("Tesla Model 3", 15),
            new Velo("VTT")
        };

        for (Vehicule v : flotte) {
            v.afficherTrajet(120);              // méthode concrète qui appelle des méthodes abstraites
        }

        // Exemple de "méthode modèle"
        System.out.println();
        Rapport r1 = new RapportTexte();
        Rapport r2 = new RapportHtml();
        r1.generer("Ventes 2026");
        r2.generer("Ventes 2026");
    }
}

// =============================================================================
abstract class Vehicule {
    private final String nom;

    Vehicule(String nom) {              // une classe abstraite peut avoir un constructeur
        this.nom = nom;
    }

    String getNom() { return nom; }

    // Méthodes ABSTRAITES : chaque véhicule DOIT dire comment il calcule ça
    abstract double coutParKm();

    abstract String energie();

    // Méthode CONCRÈTE partagée, qui s'appuie sur les méthodes abstraites
    void afficherTrajet(double km) {
        System.out.printf("%-15s (%-12s) : %6.1f km -> %6.2f €%n",
                nom, energie(), km, km * coutParKm());
    }
}

class Voiture extends Vehicule {
    private final double litresAuCent;
    private final double prixLitre;

    Voiture(String nom, double litresAuCent, double prixLitre) {
        super(nom);
        this.litresAuCent = litresAuCent;
        this.prixLitre = prixLitre;
    }

    @Override
    double coutParKm() { return litresAuCent / 100 * prixLitre; }

    @Override
    String energie() { return "essence"; }
}

class VoitureElectrique extends Vehicule {
    private final double kwhAuCent;
    private static final double PRIX_KWH = 0.25;

    VoitureElectrique(String nom, double kwhAuCent) {
        super(nom);
        this.kwhAuCent = kwhAuCent;
    }

    @Override
    double coutParKm() { return kwhAuCent / 100 * PRIX_KWH; }

    @Override
    String energie() { return "électrique"; }
}

class Velo extends Vehicule {
    Velo(String nom) {
        super(nom);
    }

    @Override
    double coutParKm() { return 0; }

    @Override
    String energie() { return "musculaire"; }
}

// Une sous-classe qui n'implémente pas toutes les méthodes abstraites
// doit elle-même être déclarée abstract :
abstract class VehiculeHybride extends Vehicule {
    VehiculeHybride(String nom) { super(nom); }

    @Override
    String energie() { return "hybride"; }
    // coutParKm() n'est pas implémentée -> la classe reste abstraite
}

// =============================================================================
//  Patron "méthode modèle" (template method)
// =============================================================================
abstract class Rapport {

    // final : les sous-classes ne peuvent pas changer l'ORDRE des étapes
    final void generer(String titre) {
        System.out.println(entete(titre));
        System.out.println(corps());
        System.out.println(pied());
    }

    abstract String entete(String titre);

    abstract String corps();

    String pied() {                      // étape avec un comportement par défaut
        return "-- fin du rapport --";
    }
}

class RapportTexte extends Rapport {
    @Override
    String entete(String titre) { return "=== " + titre.toUpperCase() + " ==="; }

    @Override
    String corps() { return "Chiffre d'affaires : 12 500 €"; }
}

class RapportHtml extends Rapport {
    @Override
    String entete(String titre) { return "<h1>" + titre + "</h1>"; }

    @Override
    String corps() { return "<p>Chiffre d'affaires : 12 500 €</p>"; }

    @Override
    String pied() { return "<footer>généré automatiquement</footer>"; }
}

/*
 * EXERCICE
 *  Créez une classe abstraite Employe avec une méthode abstraite
 *  calculerSalaire(), puis EmployeFixe (salaire mensuel) et Freelance
 *  (taux horaire × heures). Calculez la masse salariale d'un tableau d'employés.
 */
