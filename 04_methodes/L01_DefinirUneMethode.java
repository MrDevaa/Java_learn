/*
 * =============================================================================
 *  CHAPITRE 4.1 — DÉFINIR ET APPELER UNE MÉTHODE
 * =============================================================================
 *
 *  Une MÉTHODE est un bloc de code nommé et réutilisable.
 *
 *      modificateurs typeDeRetour nomMethode(type param1, type param2) {
 *          ...
 *          return valeur;      // obligatoire si le type de retour n'est pas void
 *      }
 *
 *  Exemple :
 *      static int additionner(int a, int b) {
 *          return a + b;
 *      }
 *
 *  - static : la méthode appartient à la classe (pas besoin de créer d'objet).
 *             On l'utilise ici car main est static. (Détails au chapitre 5.)
 *  - void   : la méthode ne renvoie rien.
 *  - SIGNATURE d'une méthode = son nom + la liste des types de ses paramètres.
 *
 *  Pourquoi des méthodes ?  Éviter la répétition, découper un problème,
 *  rendre le code lisible et testable.
 */

public class L01_DefinirUneMethode {

    public static void main(String[] args) {
        direBonjour();
        direBonjour();

        saluer("Alice");
        saluer("Bob");

        int resultat = additionner(3, 4);
        System.out.println("3 + 4 = " + resultat);
        System.out.println("10 + 20 = " + additionner(10, 20));    // directement dans println
        System.out.println("Imbriqué : " + additionner(additionner(1, 2), 3));

        System.out.println("Aire : " + aireRectangle(4.5, 2));
        System.out.println("17 pair ? " + estPair(17));
        System.out.println("Max : " + maximum(8, 3, 12));
        System.out.println("Valeur absolue de -8 : " + valeurAbsolue(-8));

        afficherLigne('=', 30);
        System.out.println("Mention pour 15 : " + mention(15));
        afficherLigne('-', 30);
    }

    // -------------------------------------------------------------------------
    // 1) Méthode sans paramètre et sans retour
    // -------------------------------------------------------------------------
    static void direBonjour() {
        System.out.println("Bonjour !");
    }

    // -------------------------------------------------------------------------
    // 2) Méthode avec paramètre, sans retour
    // -------------------------------------------------------------------------
    static void saluer(String prenom) {
        System.out.println("Salut " + prenom + " !");
    }

    // -------------------------------------------------------------------------
    // 3) Méthode avec paramètres ET valeur de retour
    // -------------------------------------------------------------------------
    static int additionner(int a, int b) {
        return a + b;
    }

    static double aireRectangle(double longueur, double largeur) {
        return longueur * largeur;
    }

    static boolean estPair(int n) {
        return n % 2 == 0;          // renvoie directement le résultat du test
    }

    static int maximum(int a, int b, int c) {
        int max = a;
        if (b > max) max = b;
        if (c > max) max = c;
        return max;
    }

    // -------------------------------------------------------------------------
    // 4) return arrête la méthode immédiatement
    // -------------------------------------------------------------------------
    static int valeurAbsolue(int n) {
        if (n < 0) {
            return -n;
        }
        return n;
        // Tout code placé ici serait "unreachable" -> erreur de compilation
    }

    static String mention(int note) {
        if (note >= 16) return "Très bien";
        if (note >= 14) return "Bien";
        if (note >= 12) return "Assez bien";
        if (note >= 10) return "Passable";
        return "Insuffisant";
    }

    // -------------------------------------------------------------------------
    // 5) return dans une méthode void : sortir plus tôt
    // -------------------------------------------------------------------------
    static void afficherLigne(char caractere, int longueur) {
        if (longueur <= 0) {
            return;                 // rien à afficher
        }
        System.out.println(String.valueOf(caractere).repeat(longueur));
    }
}

/*
 * EXERCICES
 *  1. Écrivez celsiusVersFahrenheit(double c)   (F = C × 9/5 + 32).
 *  2. Écrivez estPremier(int n) qui renvoie true si n est premier.
 *  3. Écrivez compterVoyelles(String s).
 *  4. Écrivez afficherTable(int n) qui affiche la table de multiplication de n.
 */
