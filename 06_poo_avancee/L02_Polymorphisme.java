/*
 * =============================================================================
 *  CHAPITRE 6.2 — LE POLYMORPHISME, LA REDÉFINITION ET LE CASTING D'OBJETS
 * =============================================================================
 *
 *  POLYMORPHISME ("plusieurs formes") : une variable du type PARENT peut
 *  contenir un objet ENFANT, et l'appel d'une méthode exécute la version
 *  de l'objet RÉEL (liaison dynamique / dynamic binding).
 *
 *      Forme f = new Cercle(2);    // upcasting (automatique)
 *      f.aire();                   // appelle Cercle.aire() !
 *
 *  REDÉFINITION (override) ≠ SURCHARGE (overload) :
 *    - Redéfinition : même signature, dans une SOUS-CLASSE -> choisie à l'EXÉCUTION
 *    - Surcharge    : même nom, paramètres différents     -> choisie à la COMPILATION
 *
 *  Règles de la redéfinition :
 *    - même nom et mêmes paramètres
 *    - type de retour identique (ou sous-type)
 *    - visibilité identique ou plus large (pas plus restrictive)
 *    - impossible de redéfinir une méthode private, static ou final
 *    - toujours mettre @Override
 *
 *  CASTING d'objets :
 *    - Upcasting   (enfant -> parent) : automatique, toujours sûr
 *    - Downcasting (parent -> enfant) : explicite (Cercle) f, peut échouer
 *      -> ClassCastException. Vérifier avant avec instanceof.
 */

public class L02_Polymorphisme {

    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // 1) Un tableau du type PARENT qui contient des objets ENFANTS
        // ---------------------------------------------------------------------
        Forme[] formes = {
            new Cercle(2),
            new Rectangle(3, 4),
            new Triangle(6, 5),
            new Carre(3)
        };

        double total = 0;
        for (Forme f : formes) {
            // Le même appel f.aire() exécute un code différent selon l'objet réel
            System.out.printf("%-10s aire = %6.2f  périmètre = %6.2f%n",
                    f.getNom(), f.aire(), f.perimetre());
            total += f.aire();
        }
        System.out.printf("Aire totale : %.2f%n", total);

        // ---------------------------------------------------------------------
        // 2) Une méthode qui accepte N'IMPORTE QUELLE forme
        // ---------------------------------------------------------------------
        afficherInfos(new Cercle(1));
        afficherInfos(new Carre(5));

        // ---------------------------------------------------------------------
        // 3) Upcasting / downcasting
        // ---------------------------------------------------------------------
        Forme f = new Rectangle(2, 8);           // upcasting automatique
        // f.estCarre();                         // ERREUR : le type Forme ne connaît pas estCarre()

        if (f instanceof Rectangle) {
            Rectangle r = (Rectangle) f;         // downcasting explicite
            System.out.println("Est un carré ? " + r.estCarre());
        }

        // Pattern matching pour instanceof (Java 16+) : test + cast en une fois
        if (f instanceof Rectangle r && r.getLargeur() > 1) {
            System.out.println("Rectangle de largeur " + r.getLargeur());
        }

        // Mauvais downcasting -> ClassCastException
        try {
            Forme cercle = new Cercle(3);
            Rectangle faux = (Rectangle) cercle;
            System.out.println(faux);
        } catch (ClassCastException e) {
            System.out.println("ClassCastException : un Cercle n'est pas un Rectangle");
        }

        // ---------------------------------------------------------------------
        // 4) Liaison dynamique (override) vs statique (overload)
        // ---------------------------------------------------------------------
        Forme forme = new Carre(2);
        decrire(forme);          // surcharge choisie selon le type DÉCLARÉ (Forme)
        forme.presenter();       // redéfinition choisie selon l'objet RÉEL (Carre)
    }

    static void afficherInfos(Forme f) {
        System.out.println("-> " + f.getNom() + " d'aire " + String.format("%.2f", f.aire()));
    }

    static void decrire(Forme f)  { System.out.println("decrire(Forme)"); }
    static void decrire(Carre c)  { System.out.println("decrire(Carre)"); }
}

// =============================================================================
class Forme {
    private final String nom;

    Forme(String nom) {
        this.nom = nom;
    }

    String getNom() { return nom; }

    double aire() { return 0; }          // version par défaut (voir L03 : classe abstraite)

    double perimetre() { return 0; }

    void presenter() {
        System.out.println("Je suis une forme : " + nom);
    }
}

class Cercle extends Forme {
    private final double rayon;

    Cercle(double rayon) {
        super("Cercle");
        this.rayon = rayon;
    }

    @Override
    double aire() { return Math.PI * rayon * rayon; }

    @Override
    double perimetre() { return 2 * Math.PI * rayon; }
}

class Rectangle extends Forme {
    private final double largeur, hauteur;

    Rectangle(double largeur, double hauteur) {
        this("Rectangle", largeur, hauteur);
    }

    protected Rectangle(String nom, double largeur, double hauteur) {
        super(nom);
        this.largeur = largeur;
        this.hauteur = hauteur;
    }

    double getLargeur() { return largeur; }

    boolean estCarre() { return largeur == hauteur; }

    @Override
    double aire() { return largeur * hauteur; }

    @Override
    double perimetre() { return 2 * (largeur + hauteur); }
}

class Carre extends Rectangle {          // un carré EST UN rectangle
    Carre(double cote) {
        super("Carré", cote, cote);
    }

    @Override
    void presenter() {
        System.out.println("Je suis un carré (redéfinition choisie à l'exécution)");
    }
}

class Triangle extends Forme {
    private final double base, hauteur;

    Triangle(double base, double hauteur) {
        super("Triangle");
        this.base = base;
        this.hauteur = hauteur;
    }

    @Override
    double aire() { return base * hauteur / 2; }

    @Override
    double perimetre() {                 // triangle isocèle pour simplifier
        double cote = Math.sqrt(hauteur * hauteur + (base / 2) * (base / 2));
        return base + 2 * cote;
    }
}

/*
 * EXERCICE
 *  Créez une classe Instrument avec jouer(), puis Guitare, Piano et Batterie
 *  qui la redéfinissent. Mettez-les dans un tableau Instrument[] et faites
 *  jouer tout l'orchestre avec une seule boucle.
 */
