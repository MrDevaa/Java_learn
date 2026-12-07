/*
 * =============================================================================
 *  CHAPITRE 7.1 — LES EXCEPTIONS : try / catch / finally
 * =============================================================================
 *
 *  Une EXCEPTION est un objet qui signale une situation anormale pendant
 *  l'exécution (division par zéro, fichier introuvable, index hors limites...).
 *  Si personne ne l'attrape, le programme s'arrête avec une "stack trace".
 *
 *  Hiérarchie (simplifiée) :
 *
 *                      Throwable
 *                     /         \
 *                 Error        Exception
 *          (grave, JVM :        /        \
 *       OutOfMemoryError)  RuntimeException   IOException, SQLException...
 *                          (NON vérifiées)     (VÉRIFIÉES = "checked")
 *                          NullPointerException
 *                          IllegalArgumentException
 *                          ArithmeticException ...
 *
 *  - Exception VÉRIFIÉE (checked) : le compilateur OBLIGE à la gérer
 *    (try/catch) ou à la déclarer (throws).
 *  - Exception NON VÉRIFIÉE (unchecked, RuntimeException) : en général un BUG
 *    du programmeur ; pas d'obligation.
 *
 *  Syntaxe :
 *      try {
 *          // code qui peut échouer
 *      } catch (TypeException e) {
 *          // que faire si ça échoue
 *      } finally {
 *          // TOUJOURS exécuté (nettoyage)
 *      }
 */

public class L01_TryCatchFinally {

    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // 1) Sans gestion : le programme planterait
        // ---------------------------------------------------------------------
        // int x = 10 / 0;   // ArithmeticException: / by zero

        // ---------------------------------------------------------------------
        // 2) try / catch
        // ---------------------------------------------------------------------
        try {
            int resultat = 10 / 0;
            System.out.println("Jamais affiché : " + resultat);
        } catch (ArithmeticException e) {
            System.out.println("Erreur attrapée : " + e.getMessage());
        }
        System.out.println("Le programme continue !");

        // ---------------------------------------------------------------------
        // 3) Plusieurs catch : du PLUS précis au PLUS général
        // ---------------------------------------------------------------------
        String[] valeurs = {"12", "abc", null};
        for (int i = 0; i <= valeurs.length; i++) {
            try {
                int n = Integer.parseInt(valeurs[i].trim());
                System.out.println("Nombre lu : " + n);
            } catch (NumberFormatException e) {
                System.out.println("Pas un nombre : " + e.getMessage());
            } catch (NullPointerException e) {
                System.out.println("Valeur nulle à l'index " + i);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Index " + i + " hors du tableau");
            }
        }

        // ---------------------------------------------------------------------
        // 4) Multi-catch (Java 7+) : un même traitement pour plusieurs types
        // ---------------------------------------------------------------------
        try {
            Object o = "texte";
            Integer entier = (Integer) o;            // ClassCastException
            System.out.println(entier);
        } catch (ClassCastException | IllegalStateException e) {
            System.out.println("Multi-catch : " + e.getClass().getSimpleName());
        }

        // ---------------------------------------------------------------------
        // 5) finally : exécuté qu'il y ait une erreur ou non
        // ---------------------------------------------------------------------
        System.out.println(diviser(10, 2));
        System.out.println(diviser(10, 0));

        // ---------------------------------------------------------------------
        // 6) Informations utiles sur une exception
        // ---------------------------------------------------------------------
        try {
            int[] tab = new int[3];
            tab[5] = 1;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Type    : " + e.getClass().getName());
            System.out.println("Message : " + e.getMessage());
            // e.printStackTrace();   // affiche toute la pile d'appels (débogage)
        }
    }

    static String diviser(int a, int b) {
        try {
            return "Résultat = " + (a / b);
        } catch (ArithmeticException e) {
            return "Division impossible";
        } finally {
            // S'exécute même après un return !
            System.out.println("  [finally] fin de diviser(" + a + ", " + b + ")");
        }
    }
}

/*
 * BONNES PRATIQUES
 *  - N'attrapez jamais une exception pour l'ignorer (catch vide) : au minimum, loggez-la.
 *  - Attrapez le type le plus précis possible, pas "Exception" partout.
 *  - Préférez prévenir (if (b != 0)) plutôt que guérir pour les erreurs prévisibles.
 *
 * EXERCICE
 *  Demandez un âge avec Scanner ; recommencez tant que la saisie n'est pas un
 *  entier valide (NumberFormatException).
 */
