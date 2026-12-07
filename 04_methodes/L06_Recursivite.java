/*
 * =============================================================================
 *  CHAPITRE 4.6 — LA RÉCURSIVITÉ
 * =============================================================================
 *
 *  Une méthode RÉCURSIVE s'appelle elle-même. Il faut toujours :
 *    1. un CAS DE BASE (condition d'arrêt), sinon StackOverflowError
 *    2. un APPEL RÉCURSIF qui se rapproche du cas de base
 *
 *  Chaque appel est empilé sur la PILE d'appels (call stack) jusqu'au cas
 *  de base, puis les résultats "remontent".
 */

public class L06_Recursivite {

    public static void main(String[] args) {
        System.out.println("5! = " + factorielle(5));

        compteARebours(5);

        System.out.println("Somme 1..100 = " + somme(100));
        System.out.println("2^10 = " + puissance(2, 10));
        System.out.println("Inverse de 'recursif' = " + inverser("recursif"));
        System.out.println("'kayak' palindrome ? " + estPalindrome("kayak"));

        System.out.print("Fibonacci : ");
        for (int i = 0; i < 15; i++) {
            System.out.print(fibonacci(i) + " ");
        }
        System.out.println();

        // Fibonacci naïf est TRÈS lent pour n grand (il recalcule les mêmes valeurs).
        // Version avec mémoïsation : on mémorise les résultats déjà calculés.
        long[] memo = new long[91];
        System.out.println("fib(90) = " + fibonacciMemo(90, memo));

        System.out.println("PGCD(48, 18) = " + pgcd(48, 18));
        System.out.println("Binaire de 42 = " + enBinaire(42));

        System.out.println("Tours de Hanoï avec 3 disques :");
        hanoi(3, 'A', 'C', 'B');

        // Erreur si pas de cas de base :
        try {
            infini(1);
        } catch (StackOverflowError e) {
            System.out.println("StackOverflowError : la pile d'appels est pleine !");
        }
    }

    /** n! = n × (n-1)!   et   0! = 1! = 1 */
    static long factorielle(int n) {
        if (n <= 1) {
            return 1;                       // cas de base
        }
        return n * factorielle(n - 1);      // appel récursif
        // factorielle(5) = 5 * factorielle(4)
        //               = 5 * 4 * factorielle(3) = ... = 5 * 4 * 3 * 2 * 1 = 120
    }

    static void compteARebours(int n) {
        if (n == 0) {
            System.out.println("Décollage !");
            return;
        }
        System.out.print(n + "... ");
        compteARebours(n - 1);
    }

    static int somme(int n) {
        return (n == 0) ? 0 : n + somme(n - 1);
    }

    static long puissance(long base, int exposant) {
        if (exposant == 0) return 1;
        return base * puissance(base, exposant - 1);
    }

    static String inverser(String s) {
        if (s.length() <= 1) return s;
        return inverser(s.substring(1)) + s.charAt(0);
    }

    static boolean estPalindrome(String s) {
        if (s.length() <= 1) return true;
        if (s.charAt(0) != s.charAt(s.length() - 1)) return false;
        return estPalindrome(s.substring(1, s.length() - 1));
    }

    static long fibonacci(int n) {
        if (n < 2) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    static long fibonacciMemo(int n, long[] memo) {
        if (n < 2) return n;
        if (memo[n] != 0) return memo[n];          // déjà calculé
        memo[n] = fibonacciMemo(n - 1, memo) + fibonacciMemo(n - 2, memo);
        return memo[n];
    }

    /** Algorithme d'Euclide */
    static int pgcd(int a, int b) {
        return (b == 0) ? a : pgcd(b, a % b);
    }

    static String enBinaire(int n) {
        if (n < 2) return String.valueOf(n);
        return enBinaire(n / 2) + (n % 2);
    }

    /** Déplace n disques de "depart" vers "arrivee" en utilisant "intermediaire". */
    static void hanoi(int n, char depart, char arrivee, char intermediaire) {
        if (n == 0) return;
        hanoi(n - 1, depart, intermediaire, arrivee);
        System.out.println("  Disque " + n + " : " + depart + " -> " + arrivee);
        hanoi(n - 1, intermediaire, arrivee, depart);
    }

    static int infini(int n) {
        return infini(n + 1);              // pas de cas de base !
    }
}

/*
 * EXERCICES
 *  1. Comptez récursivement le nombre de chiffres d'un entier.
 *  2. Calculez la somme des éléments d'un tableau récursivement.
 *  3. Écrivez une recherche dichotomique récursive.
 */
