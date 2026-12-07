/*
 * =============================================================================
 *  CHAPITRE 5.4 — LE MOT-CLÉ static
 * =============================================================================
 *
 *  static = qui appartient à la CLASSE et non à un objet particulier.
 *
 *  1. Attribut static   : UNE seule copie partagée par tous les objets
 *                         (compteur, constante, configuration...)
 *  2. Méthode static    : appelée via la classe, sans objet : Math.sqrt(16)
 *                         -> ne peut PAS utiliser "this" ni les attributs d'instance
 *  3. Bloc static       : exécuté UNE fois, au chargement de la classe
 *  4. Classe imbriquée static (voir chapitre 6)
 *
 *  Pourquoi main est static ? La JVM doit pouvoir l'appeler sans créer d'objet.
 */

public class L04_MotCleStatic {

    public static void main(String[] args) {
        System.out.println("--- début du main ---");

        // ---------------------------------------------------------------------
        // 1) Attribut static partagé
        // ---------------------------------------------------------------------
        System.out.println("Employés avant : " + Employe.getNombreEmployes());
        Employe e1 = new Employe("Alice", 3000);
        Employe e2 = new Employe("Bob", 2500);
        Employe e3 = new Employe("Chloé", 2800);
        System.out.println("Employés après : " + Employe.getNombreEmployes());
        System.out.println(e1 + "\n" + e2 + "\n" + e3);

        // Modifier un attribut static -> visible par tous les objets
        Employe.entreprise = "MegaCorp";
        System.out.println(e1.getNom() + " travaille chez " + Employe.entreprise);

        // ---------------------------------------------------------------------
        // 2) Méthodes static : classe utilitaire
        // ---------------------------------------------------------------------
        System.out.println("Moyenne : " + OutilsMath.moyenne(12, 15, 18));
        System.out.println("7 est premier ? " + OutilsMath.estPremier(7));
        System.out.println("PI arrondi : " + OutilsMath.arrondir(Math.PI, 3));

        // ---------------------------------------------------------------------
        // 3) Bloc static : voir la classe Configuration
        // ---------------------------------------------------------------------
        System.out.println("Langue : " + Configuration.LANGUE);   // déclenche le chargement
        System.out.println("Version : " + Configuration.VERSION);

        // ---------------------------------------------------------------------
        // 4) Instance vs static : tableau récapitulatif
        // ---------------------------------------------------------------------
        //  | Depuis...                   | attribut d'instance | attribut static |
        //  | méthode d'instance          |        OUI          |       OUI       |
        //  | méthode static              |        NON (*)      |       OUI       |
        //  (*) sauf en passant par un objet : obj.attribut
    }
}

class Employe {
    // Attributs static : partagés
    static String entreprise = "TechCorp";
    private static int nombreEmployes = 0;
    private static int prochainId = 1;

    // Attributs d'instance : propres à chaque employé
    private final int id;
    private final String nom;
    private double salaire;

    Employe(String nom, double salaire) {
        this.id = prochainId++;            // identifiant unique automatique
        this.nom = nom;
        this.salaire = salaire;
        nombreEmployes++;
    }

    static int getNombreEmployes() {
        // return salaire;                 // ERREUR : pas d'accès aux attributs d'instance
        return nombreEmployes;
    }

    String getNom() { return nom; }

    @Override
    public String toString() {             // utilisé par println (voir chapitre 6)
        return "#" + id + " " + nom + " (" + salaire + " €, " + entreprise + ")";
    }
}

/** Classe utilitaire : uniquement des méthodes static (comme Math ou Arrays). */
final class OutilsMath {

    private OutilsMath() { }               // constructeur privé : on ne crée pas d'objet

    static double moyenne(double... valeurs) {
        double somme = 0;
        for (double v : valeurs) somme += v;
        return valeurs.length == 0 ? 0 : somme / valeurs.length;
    }

    static boolean estPremier(int n) {
        if (n < 2) return false;
        for (int d = 2; d * d <= n; d++) {
            if (n % d == 0) return false;
        }
        return true;
    }

    static double arrondir(double valeur, int decimales) {
        double facteur = Math.pow(10, decimales);
        return Math.round(valeur * facteur) / facteur;
    }
}

class Configuration {
    static final String LANGUE;
    static final String VERSION = "1.0";

    // Bloc static : exécuté une seule fois, quand la classe est utilisée pour la 1re fois
    static {
        System.out.println("  [bloc static] chargement de la configuration...");
        LANGUE = "fr";
    }
}

/*
 * EXERCICE
 *  Créez une classe Joueur qui attribue automatiquement un numéro de maillot
 *  unique à chaque joueur créé, et une méthode static nombreDeJoueurs().
 */
