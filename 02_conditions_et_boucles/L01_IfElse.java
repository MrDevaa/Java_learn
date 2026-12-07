/*
 * =============================================================================
 *  CHAPITRE 2.1 — LES CONDITIONS : if / else if / else
 * =============================================================================
 *
 *      if (condition) {
 *          ...
 *      } else if (autreCondition) {
 *          ...
 *      } else {
 *          ...
 *      }
 *
 *  - La condition est entre PARENTHÈSES et doit être un boolean.
 *  - Les accolades sont optionnelles pour UNE seule instruction, mais
 *    il est fortement conseillé de TOUJOURS les mettre.
 */

public class L01_IfElse {

    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // 1) if simple
        // ---------------------------------------------------------------------
        int temperature = 28;
        if (temperature > 25) {
            System.out.println("Il fait chaud");
        }

        // ---------------------------------------------------------------------
        // 2) if / else
        // ---------------------------------------------------------------------
        int age = 16;
        if (age >= 18) {
            System.out.println("Vous pouvez voter");
        } else {
            System.out.println("Encore " + (18 - age) + " an(s) à attendre");
        }

        // ---------------------------------------------------------------------
        // 3) if / else if / else : plusieurs cas (le premier vrai gagne)
        // ---------------------------------------------------------------------
        int note = 14;
        String mention;
        if (note >= 16) {
            mention = "Très bien";
        } else if (note >= 14) {
            mention = "Bien";
        } else if (note >= 12) {
            mention = "Assez bien";
        } else if (note >= 10) {
            mention = "Passable";
        } else {
            mention = "Insuffisant";
        }
        System.out.println("Note " + note + "/20 -> " + mention);

        // ---------------------------------------------------------------------
        // 4) Conditions combinées
        // ---------------------------------------------------------------------
        boolean aLePermis = true;
        int ageConducteur = 22;
        if (ageConducteur >= 18 && aLePermis) {
            System.out.println("Peut conduire");
        }

        String jour = "samedi";
        if (jour.equals("samedi") || jour.equals("dimanche")) {   // equals pour les String !
            System.out.println("C'est le week-end");
        }

        // ---------------------------------------------------------------------
        // 5) Conditions imbriquées
        // ---------------------------------------------------------------------
        int nombre = -4;
        if (nombre != 0) {
            if (nombre > 0) {
                System.out.println("positif");
            } else {
                System.out.println("négatif");
            }
        } else {
            System.out.println("zéro");
        }

        // ---------------------------------------------------------------------
        // 6) Opérateur ternaire : un if/else qui renvoie une valeur
        // ---------------------------------------------------------------------
        int x = 7;
        String parite = (x % 2 == 0) ? "pair" : "impair";
        System.out.println(x + " est " + parite);

        // ---------------------------------------------------------------------
        // 7) PIÈGES
        // ---------------------------------------------------------------------
        // a) if (x = 5)   -> ERREUR de compilation : = est une affectation, == une comparaison
        // b) Le point-virgule après le if :
        //       if (x > 100);              // <- ce ; termine le if (instruction vide)
        //       { System.out.println("toujours affiché !"); }
        // c) Comparer des String avec == au lieu de equals()

        // ---------------------------------------------------------------------
        // EXEMPLE : année bissextile
        // ---------------------------------------------------------------------
        int annee = 2024;
        if ((annee % 4 == 0 && annee % 100 != 0) || annee % 400 == 0) {
            System.out.println(annee + " est bissextile");
        } else {
            System.out.println(annee + " n'est pas bissextile");
        }
    }
}

/*
 * EXERCICES
 *  1. Selon l'âge, affichez : enfant (<12), ado (<18), adulte (<65), senior.
 *  2. Calculez le prix d'un billet : -50 % pour les moins de 12 ans et plus
 *     de 65 ans, -20 % pour les étudiants.
 *  3. Trouvez le plus grand de trois nombres sans utiliser Math.max.
 */
