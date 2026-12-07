/*
 * =============================================================================
 *  CHAPITRE 1.3 — LES OPÉRATEURS
 * =============================================================================
 *
 *  1. Arithmétiques   : +  -  *  /  %
 *  2. Affectation     : =  +=  -=  *=  /=  %=
 *  3. Incrémentation  : ++  --   (préfixe ++x ou suffixe x++)
 *  4. Relationnels    : ==  !=  <  >  <=  >=     -> résultat boolean
 *  5. Logiques        : &&  ||  !
 *  6. Ternaire        : condition ? valeurSiVrai : valeurSiFaux
 *  7. Bit à bit       : &  |  ^  ~  <<  >>  >>>
 *
 *  + la classe Math pour les calculs avancés.
 */

public class L03_Operateurs {

    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // 1) Arithmétiques
        // ---------------------------------------------------------------------
        int a = 17, b = 5;
        System.out.println("a + b = " + (a + b));   // 22
        System.out.println("a - b = " + (a - b));   // 12
        System.out.println("a * b = " + (a * b));   // 85
        System.out.println("a / b = " + (a / b));   // 3   !!! division ENTIÈRE entre deux int
        System.out.println("a % b = " + (a % b));   // 2   modulo = reste de la division

        // Pour avoir un résultat décimal, au moins un des deux doit être décimal
        System.out.println("a / (double) b = " + (a / (double) b));  // 3.4
        System.out.println("17.0 / 5 = " + (17.0 / 5));              // 3.4

        // Division par zéro
        // System.out.println(5 / 0);           // ArithmeticException (entiers)
        System.out.println(5.0 / 0);            // Infinity (décimaux)

        // Savoir si un nombre est pair
        int n = 42;
        System.out.println(n + " est pair ? " + (n % 2 == 0));

        // ---------------------------------------------------------------------
        // 2) Affectation composée
        // ---------------------------------------------------------------------
        int score = 10;
        score += 5;   // score = score + 5  -> 15
        score -= 3;   // 12
        score *= 2;   // 24
        score /= 4;   // 6
        score %= 4;   // 2
        System.out.println("score = " + score);

        // ---------------------------------------------------------------------
        // 3) Incrémentation : x++ (suffixe) vs ++x (préfixe)
        // ---------------------------------------------------------------------
        int x = 5;
        int y = x++;      // y reçoit 5, PUIS x devient 6
        System.out.println("x = " + x + ", y = " + y);   // x = 6, y = 5
        int z = ++x;      // x devient 7, PUIS z reçoit 7
        System.out.println("x = " + x + ", z = " + z);   // x = 7, z = 7
        x--;
        System.out.println("x après x-- : " + x);        // 6

        // ---------------------------------------------------------------------
        // 4) Relationnels (comparaison)
        // ---------------------------------------------------------------------
        System.out.println(5 == 5);   // true
        System.out.println(5 != 3);   // true
        System.out.println(5 > 3);    // true
        System.out.println(5 <= 4);   // false
        // ATTENTION : pour comparer des String, utiliser .equals() et non == (voir L06)

        // ---------------------------------------------------------------------
        // 5) Logiques
        // ---------------------------------------------------------------------
        int age = 22;
        boolean aLePermis = true;
        System.out.println("Peut conduire : " + (age >= 18 && aLePermis));   // ET
        System.out.println("Week-end ou férié : " + (false || true));        // OU
        System.out.println("Non : " + !aLePermis);                           // NON

        // && et || sont "court-circuit" : la 2e partie n'est évaluée que si nécessaire
        int diviseur = 0;
        if (diviseur != 0 && 10 / diviseur > 1) {    // pas d'erreur : 10/0 n'est jamais calculé
            System.out.println("jamais affiché");
        }
        System.out.println("Pas de division par zéro grâce au court-circuit");

        // ---------------------------------------------------------------------
        // 6) Ternaire
        // ---------------------------------------------------------------------
        String statut = (age >= 18) ? "majeur" : "mineur";
        System.out.println("Statut : " + statut);
        int max = (a > b) ? a : b;
        System.out.println("Max de a et b : " + max);

        // ---------------------------------------------------------------------
        // 7) Bit à bit (plus rare)
        // ---------------------------------------------------------------------
        int p = 0b1100, q = 0b1010;     // 12 et 10
        System.out.println("p & q  = " + Integer.toBinaryString(p & q));   // 1000
        System.out.println("p | q  = " + Integer.toBinaryString(p | q));   // 1110
        System.out.println("p ^ q  = " + Integer.toBinaryString(p ^ q));   // 0110
        System.out.println("p << 1 = " + (p << 1));                        // 24 (×2)
        System.out.println("p >> 2 = " + (p >> 2));                        // 3  (÷4)

        // ---------------------------------------------------------------------
        // 8) Priorité des opérateurs (du plus fort au plus faible, simplifié)
        //    ()  >  ++ -- !  >  * / %  >  + -  >  < > <= >=  >  == !=  >  &&  >  ||  >  ?:  >  =
        // ---------------------------------------------------------------------
        System.out.println(2 + 3 * 4);      // 14
        System.out.println((2 + 3) * 4);    // 20
        System.out.println("1" + 2 + 3);    // "123" : de gauche à droite, String + int = String
        System.out.println(1 + 2 + "3");    // "33"  : 1 + 2 = 3 d'abord, puis "3" + "3"

        // ---------------------------------------------------------------------
        // 9) La classe Math
        // ---------------------------------------------------------------------
        System.out.println("racine de 16 : " + Math.sqrt(16));
        System.out.println("2 puissance 10 : " + Math.pow(2, 10));
        System.out.println("valeur absolue : " + Math.abs(-7));
        System.out.println("max / min : " + Math.max(3, 9) + " / " + Math.min(3, 9));
        System.out.println("arrondi : " + Math.round(2.6) + ", plancher : " + Math.floor(2.6)
                + ", plafond : " + Math.ceil(2.1));
        System.out.println("PI : " + Math.PI);
        int de = (int) (Math.random() * 6) + 1;   // nombre aléatoire entre 1 et 6
        System.out.println("Lancer de dé : " + de);
    }
}

/*
 * EXERCICES
 *  1. Convertissez 3725 secondes en heures, minutes, secondes avec / et %.
 *  2. Vérifiez si une année est bissextile :
 *     (divisible par 4 ET pas par 100) OU divisible par 400.
 *  3. Calculez l'aire d'un cercle de rayon 5 avec Math.PI et Math.pow.
 */
