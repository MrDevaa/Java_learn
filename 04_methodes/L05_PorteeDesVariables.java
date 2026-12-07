/*
 * =============================================================================
 *  CHAPITRE 4.5 — PORTÉE (SCOPE) ET DURÉE DE VIE DES VARIABLES
 * =============================================================================
 *
 *  La PORTÉE d'une variable = la zone du code où elle est utilisable.
 *  Règle : une variable n'existe que dans le BLOC { } où elle est déclarée
 *          (et dans les blocs imbriqués).
 *
 *   - Variable LOCALE      : déclarée dans une méthode ou un bloc.
 *                            Doit être initialisée avant utilisation.
 *   - Paramètre            : local à la méthode.
 *   - Variable de CLASSE   : (static) déclarée dans la classe, hors méthode.
 *                            Visible dans toute la classe. Valeur par défaut 0/null/false.
 *   - Attribut d'INSTANCE  : voir chapitre 5 (POO).
 *
 *  Mémoire : les variables locales vivent sur la PILE (stack) et disparaissent
 *  à la fin de la méthode. Les objets vivent sur le TAS (heap) et sont
 *  libérés par le ramasse-miettes (garbage collector).
 */

public class L05_PorteeDesVariables {

    // Variable de classe : visible par toutes les méthodes de la classe
    static int compteurAppels = 0;
    static final String APPLICATION = "Démo portée";

    public static void main(String[] args) {
        int x = 10;                         // locale à main

        if (x > 5) {
            int y = 20;                     // locale au bloc if
            System.out.println("x + y = " + (x + y));    // x est visible ici
        }
        // System.out.println(y);           // ERREUR : y n'existe plus ici

        for (int i = 0; i < 3; i++) {
            // i n'existe que dans la boucle
        }
        // System.out.println(i);           // ERREUR

        // Une variable locale DOIT être initialisée avant d'être lue
        int z;
        // System.out.println(z);           // ERREUR : variable might not have been initialized
        z = 5;
        System.out.println("z = " + z);

        // On ne peut pas redéclarer une variable déjà visible
        // int x = 3;                        // ERREUR : x est déjà défini

        // Variable de classe : modifiée par plusieurs méthodes
        incrementer();
        incrementer();
        incrementer();
        System.out.println(APPLICATION + " : " + compteurAppels + " appels");

        // Masquage (shadowing) : une variable locale peut avoir le même nom
        // qu'une variable de classe. Elle la "cache" dans sa portée.
        masquage();
        System.out.println("compteurAppels (classe) = " + compteurAppels);

        // Les variables locales d'une méthode sont indépendantes
        int resultat = calcul(3);
        System.out.println("calcul(3) = " + resultat + ", x dans main = " + x);
    }

    static void incrementer() {
        compteurAppels++;
        // System.out.println(x);           // ERREUR : x est local à main
    }

    static void masquage() {
        int compteurAppels = 999;           // variable locale qui masque celle de la classe
        System.out.println("compteurAppels (local) = " + compteurAppels);
        System.out.println("compteurAppels (classe via le nom de classe) = "
                + L05_PorteeDesVariables.compteurAppels);
    }

    static int calcul(int x) {              // ce x n'a rien à voir avec celui de main
        x = x * 100;
        return x;
    }
}
