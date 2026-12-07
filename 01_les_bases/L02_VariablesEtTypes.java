/*
 * =============================================================================
 *  CHAPITRE 1.2 — VARIABLES ET TYPES DE DONNÉES
 * =============================================================================
 *
 *  Une VARIABLE est une case mémoire qui porte un NOM et un TYPE.
 *      type nom = valeur;          ex :  int age = 25;
 *
 *  Les 8 TYPES PRIMITIFS :
 *  ┌──────────┬─────────┬──────────────────────────────────┬───────────────┐
 *  │ Type     │ Taille  │ Valeurs                          │ Exemple       │
 *  ├──────────┼─────────┼──────────────────────────────────┼───────────────┤
 *  │ byte     │ 1 octet │ -128 à 127                       │ byte b = 10;  │
 *  │ short    │ 2 oct.  │ -32 768 à 32 767                 │ short s = 5;  │
 *  │ int      │ 4 oct.  │ environ -2,1 à 2,1 milliards     │ int i = 42;   │
 *  │ long     │ 8 oct.  │ très grands entiers (suffixe L)  │ long l = 9L;  │
 *  │ float    │ 4 oct.  │ décimal ~7 chiffres (suffixe f)  │ 3.14f         │
 *  │ double   │ 8 oct.  │ décimal ~15 chiffres (défaut)    │ 3.14          │
 *  │ char     │ 2 oct.  │ un caractère Unicode             │ 'A'           │
 *  │ boolean  │ -       │ true / false                     │ true          │
 *  └──────────┴─────────┴──────────────────────────────────┴───────────────┘
 *
 *  Les autres types sont des TYPES RÉFÉRENCE (objets) : String, tableaux,
 *  classes... Leur valeur par défaut est null.
 *
 *  Conventions de nommage :
 *   - variables et méthodes : camelCase      -> monAge, calculerTotal()
 *   - classes               : PascalCase     -> CompteBancaire
 *   - constantes            : MAJUSCULES     -> TAUX_TVA
 */

public class L02_VariablesEtTypes {

    // Une CONSTANTE : "final" empêche toute modification. "static" : partagée.
    static final double TAUX_TVA = 0.20;

    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // 1) Déclaration puis affectation, ou les deux en même temps
        // ---------------------------------------------------------------------
        int age;            // déclaration
        age = 25;           // affectation
        int annee = 2026;   // déclaration + initialisation

        // ---------------------------------------------------------------------
        // 2) Les types primitifs
        // ---------------------------------------------------------------------
        byte petitNombre = 100;
        short moyenNombre = 30_000;          // le _ améliore la lisibilité
        int population = 2_100_000;
        long distanceSoleil = 149_600_000_000L;   // L obligatoire au-delà de int
        float prix = 19.99f;                 // f obligatoire pour un float
        double pi = 3.141592653589793;
        char initiale = 'A';                 // apostrophes simples pour un char
        boolean estMajeur = true;

        System.out.println("byte    : " + petitNombre);
        System.out.println("short   : " + moyenNombre);
        System.out.println("int     : " + population);
        System.out.println("long    : " + distanceSoleil);
        System.out.println("float   : " + prix);
        System.out.println("double  : " + pi);
        System.out.println("char    : " + initiale);
        System.out.println("boolean : " + estMajeur);
        System.out.println("age = " + age + ", année = " + annee);

        // ---------------------------------------------------------------------
        // 3) Limites des types (attention au dépassement / overflow)
        // ---------------------------------------------------------------------
        System.out.println("int max  : " + Integer.MAX_VALUE);
        System.out.println("long max : " + Long.MAX_VALUE);
        int deborde = Integer.MAX_VALUE + 1;      // dépasse la limite...
        System.out.println("MAX + 1  : " + deborde + "  (overflow : on revient au minimum !)");

        // ---------------------------------------------------------------------
        // 4) Le type char est en fait un nombre (code Unicode)
        // ---------------------------------------------------------------------
        char lettre = 'B';
        System.out.println((int) lettre);         // 66
        System.out.println((char) (lettre + 1));  // C

        // ---------------------------------------------------------------------
        // 5) Les littéraux (façons d'écrire une valeur)
        // ---------------------------------------------------------------------
        int decimal = 255;
        int binaire = 0b1111_1111;      // préfixe 0b
        int hexa = 0xFF;                // préfixe 0x
        int octal = 0377;               // préfixe 0
        double scientifique = 1.5e3;    // 1500.0
        System.out.println(decimal + " " + binaire + " " + hexa + " " + octal + " " + scientifique);

        // ---------------------------------------------------------------------
        // 6) Les constantes
        // ---------------------------------------------------------------------
        final int JOURS_PAR_SEMAINE = 7;
        // JOURS_PAR_SEMAINE = 8;       // ERREUR de compilation : final
        System.out.println("Prix TTC de 100 € : " + 100 * (1 + TAUX_TVA));
        System.out.println("Jours : " + JOURS_PAR_SEMAINE);

        // ---------------------------------------------------------------------
        // 7) String : le type référence le plus utilisé (voir L06)
        // ---------------------------------------------------------------------
        String nom = "Alice";             // guillemets doubles pour une String
        System.out.println("Bonjour " + nom);

        // ---------------------------------------------------------------------
        // 8) var : inférence de type (Java 10+), pour les variables LOCALES
        //    Le type est déduit à la compilation : la variable reste typée !
        // ---------------------------------------------------------------------
        var ville = "Paris";              // String
        var nombre = 42;                  // int
        // nombre = "texte";              // ERREUR : nombre est un int
        System.out.println(ville + " " + nombre);

        // ---------------------------------------------------------------------
        // 9) Primitif vs référence : différence en mémoire
        //    - primitif : la variable contient directement la valeur (pile / stack)
        //    - référence : la variable contient l'ADRESSE d'un objet (tas / heap)
        // ---------------------------------------------------------------------
        int a = 10;
        int b = a;          // copie de la valeur
        b = 20;
        System.out.println("a = " + a + ", b = " + b);   // a = 10 : a n'a pas changé

        int[] t1 = {1, 2, 3};
        int[] t2 = t1;      // copie de l'ADRESSE : même tableau !
        t2[0] = 99;
        System.out.println("t1[0] = " + t1[0]);          // 99 : t1 a changé aussi
    }
}

/*
 * EXERCICES
 *  1. Déclarez des variables pour décrire un produit (nom, prix, quantité,
 *     enStock) avec les types les plus adaptés et affichez-les.
 *  2. Échangez les valeurs de deux variables int (avec une variable temporaire).
 *  3. Que se passe-t-il avec : byte b = (byte) 200; ? Pourquoi ?
 */
