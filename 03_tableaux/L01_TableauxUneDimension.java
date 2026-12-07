/*
 * =============================================================================
 *  CHAPITRE 3.1 — LES TABLEAUX À UNE DIMENSION
 * =============================================================================
 *
 *  Un TABLEAU (array) stocke plusieurs valeurs DU MÊME TYPE.
 *  Sa TAILLE EST FIXE : elle est choisie à la création et ne change plus.
 *
 *      type[] nom = new type[taille];        ex : int[] notes = new int[5];
 *      type[] nom = {v1, v2, v3};            ex : int[] notes = {12, 15, 9};
 *
 *  - Les index commencent à 0 et vont jusqu'à taille - 1.
 *  - nom.length donne la taille (attribut, pas de parenthèses).
 *  - Accéder à un index invalide -> ArrayIndexOutOfBoundsException.
 *
 *  Valeurs par défaut : 0 (nombres), false (boolean), '\u0000' (char), null (objets).
 */

public class L01_TableauxUneDimension {

    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // 1) Création
        // ---------------------------------------------------------------------
        int[] notes = new int[5];                       // 5 cases valant 0
        double[] prix = {9.99, 19.5, 4.25};             // initialisation directe
        String[] jours = {"lun", "mar", "mer", "jeu", "ven"};
        boolean[] presences = new boolean[3];           // false, false, false
        String[] noms = new String[2];                  // null, null

        System.out.println("Taille de notes : " + notes.length);
        System.out.println("notes[0] par défaut : " + notes[0]);
        System.out.println("presences[0] par défaut : " + presences[0]);
        System.out.println("noms[0] par défaut : " + noms[0]);

        // ---------------------------------------------------------------------
        // 2) Lire et modifier
        // ---------------------------------------------------------------------
        notes[0] = 12;
        notes[1] = 15;
        notes[2] = 9;
        notes[3] = 18;
        notes[4] = 14;
        System.out.println("Première note : " + notes[0]);
        System.out.println("Dernière note : " + notes[notes.length - 1]);
        System.out.println("Deuxième prix : " + prix[1]);

        // ---------------------------------------------------------------------
        // 3) Parcourir
        // ---------------------------------------------------------------------
        for (int i = 0; i < jours.length; i++) {       // avec l'index
            System.out.println("Jour " + i + " : " + jours[i]);
        }
        for (double p : prix) {                         // for-each (lecture seule)
            System.out.print(p + " € ");
        }
        System.out.println();

        // ---------------------------------------------------------------------
        // 4) Calculs classiques : somme, moyenne, min, max
        // ---------------------------------------------------------------------
        int somme = 0;
        int min = notes[0];
        int max = notes[0];
        for (int note : notes) {
            somme += note;
            if (note < min) min = note;
            if (note > max) max = note;
        }
        double moyenne = (double) somme / notes.length;
        System.out.printf("Somme = %d, moyenne = %.2f, min = %d, max = %d%n", somme, moyenne, min, max);

        // Compter les éléments qui respectent une condition
        int nbAuDessus = 0;
        for (int note : notes) {
            if (note >= 12) nbAuDessus++;
        }
        System.out.println(nbAuDessus + " notes >= 12");

        // ---------------------------------------------------------------------
        // 5) Erreur : index hors limites
        // ---------------------------------------------------------------------
        try {
            notes[5] = 20;                  // index 5 n'existe pas (0 à 4)
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        // ---------------------------------------------------------------------
        // 6) Un tableau est un OBJET : la variable contient une RÉFÉRENCE
        // ---------------------------------------------------------------------
        int[] original = {1, 2, 3};
        int[] alias = original;             // même tableau !
        alias[0] = 99;
        System.out.println("original[0] = " + original[0]);   // 99

        int[] copie = original.clone();     // vraie copie
        copie[1] = 0;
        System.out.println("original[1] = " + original[1]);   // 2 : inchangé

        // ---------------------------------------------------------------------
        // 7) Inverser un tableau "sur place"
        // ---------------------------------------------------------------------
        int[] t = {1, 2, 3, 4, 5};
        for (int i = 0; i < t.length / 2; i++) {
            int temp = t[i];
            t[i] = t[t.length - 1 - i];
            t[t.length - 1 - i] = temp;
        }
        for (int v : t) System.out.print(v + " ");     // 5 4 3 2 1
        System.out.println();

        // ---------------------------------------------------------------------
        // 8) Inconvénient des tableaux : taille fixe
        //    Pour "ajouter" un élément, il faut créer un tableau plus grand.
        //    -> C'est pourquoi on utilise souvent ArrayList (chapitre 8).
        // ---------------------------------------------------------------------
        int[] petit = {1, 2, 3};
        int[] grand = new int[petit.length + 1];
        for (int i = 0; i < petit.length; i++) {
            grand[i] = petit[i];
        }
        grand[3] = 4;
        System.out.println("Nouveau tableau de taille " + grand.length);
    }
}

/*
 * EXERCICES
 *  1. Créez un tableau de 10 entiers aléatoires entre 1 et 100 et affichez-le.
 *  2. Trouvez la position (index) du plus grand élément.
 *  3. Comptez combien de fois un nombre donné apparaît dans un tableau.
 *  4. Vérifiez si un tableau est trié par ordre croissant.
 */
