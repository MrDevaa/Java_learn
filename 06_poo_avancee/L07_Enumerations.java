/*
 * =============================================================================
 *  CHAPITRE 6.7 — LES ÉNUMÉRATIONS (enum)
 * =============================================================================
 *
 *  Un enum est un type qui a un nombre FINI de valeurs connues à l'avance :
 *  jours de la semaine, statuts, niveaux de difficulté, couleurs...
 *
 *      enum Jour { LUNDI, MARDI, MERCREDI, JEUDI, VENDREDI, SAMEDI, DIMANCHE }
 *
 *  Avantages par rapport à des constantes int ou String :
 *    - sûr : impossible de passer une valeur invalide
 *    - lisible, et utilisable dans un switch
 *
 *  En Java, un enum est une vraie CLASSE : il peut avoir des attributs, un
 *  constructeur (toujours private), des méthodes, et implémenter des interfaces.
 *
 *  Méthodes fournies : values(), valueOf("NOM"), name(), ordinal(), compareTo()
 */

public class L07_Enumerations {

    // ---------------------------------------------------------------------
    // 1) Enum simple
    // ---------------------------------------------------------------------
    enum Jour {
        LUNDI, MARDI, MERCREDI, JEUDI, VENDREDI, SAMEDI, DIMANCHE;

        boolean estWeekend() {
            return this == SAMEDI || this == DIMANCHE;
        }
    }

    // ---------------------------------------------------------------------
    // 2) Enum avec attributs, constructeur et méthodes
    // ---------------------------------------------------------------------
    enum Planete {
        MERCURE(3.303e+23, 2.4397e6),
        TERRE(5.976e+24, 6.37814e6),
        JUPITER(1.9e+27, 7.1492e7);

        private static final double G = 6.67300E-11;
        private final double masse;      // en kg
        private final double rayon;      // en mètres

        Planete(double masse, double rayon) {   // constructeur implicitement private
            this.masse = masse;
            this.rayon = rayon;
        }

        double gravite() {
            return G * masse / (rayon * rayon);
        }

        double poidsSur(double masseKg) {
            return masseKg * gravite();
        }
    }

    // ---------------------------------------------------------------------
    // 3) Enum avec un comportement différent par valeur
    // ---------------------------------------------------------------------
    enum OperationCalc {
        ADDITION("+") {
            @Override double appliquer(double a, double b) { return a + b; }
        },
        SOUSTRACTION("-") {
            @Override double appliquer(double a, double b) { return a - b; }
        },
        MULTIPLICATION("×") {
            @Override double appliquer(double a, double b) { return a * b; }
        };

        private final String symbole;

        OperationCalc(String symbole) { this.symbole = symbole; }

        String getSymbole() { return symbole; }

        abstract double appliquer(double a, double b);
    }

    enum Statut { EN_ATTENTE, EN_COURS, TERMINE }

    public static void main(String[] args) {

        // Utilisation simple
        Jour aujourdHui = Jour.SAMEDI;
        System.out.println("Aujourd'hui : " + aujourdHui);
        System.out.println("Week-end ? " + aujourdHui.estWeekend());
        System.out.println("name() = " + aujourdHui.name() + ", ordinal() = " + aujourdHui.ordinal());

        // Parcourir toutes les valeurs
        for (Jour j : Jour.values()) {
            System.out.print(j + (j.estWeekend() ? "* " : " "));
        }
        System.out.println();

        // Convertir une String en enum
        Jour j = Jour.valueOf("MARDI");
        System.out.println("valueOf : " + j);
        try {
            Jour.valueOf("FUNDI");
        } catch (IllegalArgumentException e) {
            System.out.println("Valeur inconnue : " + e.getMessage());
        }

        // Comparer : == fonctionne avec les enums (une seule instance par valeur)
        System.out.println("j == Jour.MARDI ? " + (j == Jour.MARDI));

        // switch sur un enum
        String humeur = switch (aujourdHui) {
            case LUNDI -> "Courage !";
            case VENDREDI -> "Bientôt le week-end";
            case SAMEDI, DIMANCHE -> "Repos !";
            default -> "Au travail";
        };
        System.out.println(humeur);

        // Enum avec attributs
        double masse = 70;
        for (Planete p : Planete.values()) {
            System.out.printf("Poids de %.0f kg sur %-8s : %7.2f N%n", masse, p, p.poidsSur(masse));
        }

        // Enum avec méthode abstraite
        for (OperationCalc op : OperationCalc.values()) {
            System.out.println("6 " + op.getSymbole() + " 3 = " + op.appliquer(6, 3));
        }

        // Faire avancer un statut
        Statut s = Statut.EN_ATTENTE;
        while (s != Statut.TERMINE) {
            System.out.print(s + " -> ");
            s = Statut.values()[s.ordinal() + 1];
        }
        System.out.println(s);
    }
}

/*
 * EXERCICE
 *  Créez un enum Taille (S, M, L, XL) avec un attribut prixSupplement et une
 *  méthode prixFinal(double prixBase).
 */
