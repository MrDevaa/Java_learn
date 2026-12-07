/*
 * =============================================================================
 *  CHAPITRE 2.3 — LA BOUCLE for
 * =============================================================================
 *
 *  À utiliser quand on SAIT combien de fois répéter.
 *
 *      for (initialisation; condition; mise à jour) {
 *          ...
 *      }
 *
 *      for (int i = 0; i < 5; i++)  -> i vaut 0, 1, 2, 3, 4
 *
 *  Boucle "for-each" (for amélioré) pour parcourir un tableau / une collection :
 *      for (String nom : noms) { ... }
 */

public class L03_BoucleFor {

    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // 1) Compter
        // ---------------------------------------------------------------------
        for (int i = 0; i < 5; i++) {
            System.out.print(i + " ");          // 0 1 2 3 4
        }
        System.out.println();

        for (int i = 1; i <= 10; i += 2) {      // de 2 en 2
            System.out.print(i + " ");          // 1 3 5 7 9
        }
        System.out.println();

        for (int i = 10; i > 0; i--) {          // compte à rebours
            System.out.print(i + " ");
        }
        System.out.println("Décollage !");

        // ---------------------------------------------------------------------
        // 2) Accumuler un résultat
        // ---------------------------------------------------------------------
        int somme = 0;
        for (int i = 1; i <= 100; i++) {
            somme += i;
        }
        System.out.println("Somme de 1 à 100 : " + somme);   // 5050

        long factorielle = 1;
        for (int i = 2; i <= 15; i++) {
            factorielle *= i;
        }
        System.out.println("15! = " + factorielle);

        // ---------------------------------------------------------------------
        // 3) for-each : parcourir un tableau
        // ---------------------------------------------------------------------
        String[] fruits = {"pomme", "banane", "cerise"};
        for (String fruit : fruits) {
            System.out.println("J'aime les " + fruit + "s");
        }

        // Avec l'index : boucle for classique
        for (int i = 0; i < fruits.length; i++) {
            System.out.println((i + 1) + ". " + fruits[i]);
        }

        // ---------------------------------------------------------------------
        // 4) Boucles imbriquées : table de multiplication
        // ---------------------------------------------------------------------
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.printf("%4d", i * j);
            }
            System.out.println();
        }

        // ---------------------------------------------------------------------
        // 5) Dessiner des formes
        // ---------------------------------------------------------------------
        int hauteur = 5;
        for (int i = 1; i <= hauteur; i++) {
            System.out.println(" ".repeat(hauteur - i) + "*".repeat(2 * i - 1));
        }

        // Version sans repeat (pour bien comprendre les boucles imbriquées)
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("# ");
            }
            System.out.println();
        }

        // ---------------------------------------------------------------------
        // 6) Plusieurs variables dans le for
        // ---------------------------------------------------------------------
        for (int i = 0, j = 10; i < j; i++, j--) {
            System.out.print("(" + i + "," + j + ") ");
        }
        System.out.println();

        // ---------------------------------------------------------------------
        // 7) FizzBuzz : l'exercice classique des entretiens
        // ---------------------------------------------------------------------
        for (int i = 1; i <= 15; i++) {
            if (i % 15 == 0) System.out.print("FizzBuzz ");
            else if (i % 3 == 0) System.out.print("Fizz ");
            else if (i % 5 == 0) System.out.print("Buzz ");
            else System.out.print(i + " ");
        }
        System.out.println();
    }
}

/*
 * EXERCICES
 *  1. Affichez tous les nombres pairs entre 1 et 50.
 *  2. Affichez la table de multiplication de 7 (7 x 1 = 7 ... 7 x 10 = 70).
 *  3. Dessinez un carré creux de 5 x 5 avec des *.
 *  4. Comptez les nombres premiers entre 1 et 100.
 */
