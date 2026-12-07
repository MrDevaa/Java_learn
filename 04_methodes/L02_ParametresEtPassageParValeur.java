import java.util.Arrays;

/*
 * =============================================================================
 *  CHAPITRE 4.2 — PARAMÈTRES : JAVA PASSE TOUJOURS PAR VALEUR
 * =============================================================================
 *
 *  Vocabulaire :
 *    PARAMÈTRE : variable dans la définition   static void f(int x)  -> x
 *    ARGUMENT  : valeur passée lors de l'appel f(5)                   -> 5
 *
 *  En Java, les arguments sont TOUJOURS passés PAR VALEUR (une copie) :
 *    - type primitif  : on copie la VALEUR -> la méthode ne peut pas modifier
 *                       la variable de l'appelant.
 *    - type référence : on copie la RÉFÉRENCE (l'adresse) -> la méthode peut
 *                       modifier le CONTENU de l'objet, mais pas faire pointer
 *                       la variable de l'appelant vers un autre objet.
 */

public class L02_ParametresEtPassageParValeur {

    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // 1) Primitif : la variable d'origine ne change pas
        // ---------------------------------------------------------------------
        int nombre = 10;
        doubler(nombre);
        System.out.println("Après doubler(nombre) : " + nombre);   // 10 !

        // Pour récupérer le résultat, il faut le RENVOYER
        nombre = doublerEtRenvoyer(nombre);
        System.out.println("Après doublerEtRenvoyer : " + nombre); // 20

        // ---------------------------------------------------------------------
        // 2) Tableau (référence) : le contenu PEUT être modifié
        // ---------------------------------------------------------------------
        int[] valeurs = {1, 2, 3};
        doublerTableau(valeurs);
        System.out.println("Après doublerTableau : " + Arrays.toString(valeurs));   // [2, 4, 6]

        // ... mais réaffecter le paramètre n'a pas d'effet à l'extérieur
        remplacerTableau(valeurs);
        System.out.println("Après remplacerTableau : " + Arrays.toString(valeurs)); // [2, 4, 6]

        // ---------------------------------------------------------------------
        // 3) String : référence, mais IMMUABLE -> se comporte comme un primitif
        // ---------------------------------------------------------------------
        String texte = "java";
        mettreEnMajuscules(texte);
        System.out.println("Après mettreEnMajuscules : " + texte);   // java

        // ---------------------------------------------------------------------
        // 4) Renvoyer plusieurs valeurs : via un tableau (ou un objet / record, ch. 5)
        // ---------------------------------------------------------------------
        int[] stats = minEtMax(new int[]{5, 2, 9, 1, 7});
        System.out.println("min = " + stats[0] + ", max = " + stats[1]);

        // ---------------------------------------------------------------------
        // 5) Paramètre final : ne peut pas être réaffecté dans la méthode
        // ---------------------------------------------------------------------
        System.out.println(prixTTC(100.0));
    }

    static void doubler(int x) {
        x = x * 2;                          // modifie seulement la COPIE locale
        System.out.println("  dans doubler, x = " + x);
    }

    static int doublerEtRenvoyer(int x) {
        return x * 2;
    }

    static void doublerTableau(int[] t) {
        for (int i = 0; i < t.length; i++) {
            t[i] *= 2;                      // modifie l'objet partagé
        }
    }

    static void remplacerTableau(int[] t) {
        t = new int[]{0, 0, 0};             // la copie locale pointe ailleurs, c'est tout
    }

    static void mettreEnMajuscules(String s) {
        s = s.toUpperCase();                // crée une nouvelle String locale
    }

    static int[] minEtMax(int[] t) {
        int min = t[0], max = t[0];
        for (int v : t) {
            min = Math.min(min, v);
            max = Math.max(max, v);
        }
        return new int[]{min, max};
    }

    static double prixTTC(final double prixHT) {
        // prixHT = 0;   // ERREUR : paramètre final
        return prixHT * 1.2;
    }
}
