import java.util.ArrayList;
import java.util.List;

/*
 * =============================================================================
 *  CHAPITRE 8.1 — LES GÉNÉRIQUES (Generics)
 * =============================================================================
 *
 *  Les génériques permettent d'écrire une classe ou une méthode UNE SEULE
 *  FOIS, utilisable avec n'importe quel type, tout en gardant la sécurité
 *  du typage à la compilation.
 *
 *      List<String> noms = new ArrayList<>();   // <> = "diamond", type déduit
 *      noms.add("Alice");
 *      noms.add(42);        // ERREUR DE COMPILATION : c'est voulu !
 *
 *  Conventions de nommage des paramètres de type :
 *      T = Type, E = Element, K = Key, V = Value, R = Result, N = Number
 *
 *  Jokers (wildcards) — règle "PECS" (Producer Extends, Consumer Super) :
 *      List<?>                 : liste de n'importe quoi (lecture seule)
 *      List<? extends Number>  : on LIT des Number (producteur)
 *      List<? super Integer>   : on ÉCRIT des Integer (consommateur)
 */

public class L01_Generiques {

    // -------------------------------------------------------------------------
    // 1) Classe générique
    // -------------------------------------------------------------------------
    static class Boite<T> {
        private T contenu;

        void ranger(T objet) { this.contenu = objet; }
        T recuperer()        { return contenu; }
        boolean estVide()    { return contenu == null; }
    }

    // -------------------------------------------------------------------------
    // 2) Plusieurs paramètres de type
    // -------------------------------------------------------------------------
    record Paire<A, B>(A premier, B second) {
        <C> Paire<A, C> avecSecond(C nouveau) {
            return new Paire<>(premier, nouveau);
        }
    }

    // -------------------------------------------------------------------------
    // 3) Méthode générique : <T> avant le type de retour
    // -------------------------------------------------------------------------
    static <T> T dernier(List<T> liste) {
        if (liste.isEmpty()) {
            throw new IllegalArgumentException("Liste vide");
        }
        return liste.get(liste.size() - 1);
    }

    // -------------------------------------------------------------------------
    // 4) Type borné : T doit être Comparable à lui-même
    // -------------------------------------------------------------------------
    static <T extends Comparable<T>> T maximum(List<T> liste) {
        T max = liste.get(0);
        for (T element : liste) {
            if (element.compareTo(max) > 0) {
                max = element;
            }
        }
        return max;
    }

    // -------------------------------------------------------------------------
    // 5) Jokers
    // -------------------------------------------------------------------------
    static double somme(List<? extends Number> nombres) {      // producteur : extends
        double total = 0;
        for (Number n : nombres) {
            total += n.doubleValue();
        }
        return total;
    }

    static void remplir(List<? super Integer> cible, int combien) {  // consommateur : super
        for (int i = 1; i <= combien; i++) {
            cible.add(i);
        }
    }

    static void afficherTout(List<?> liste) {
        for (Object o : liste) {
            System.out.print(o + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Boite<String> boiteTexte = new Boite<>();
        boiteTexte.ranger("Un secret");
        String texte = boiteTexte.recuperer();          // pas de cast nécessaire
        System.out.println(texte);

        Boite<Integer> boiteNombre = new Boite<>();
        System.out.println("Vide ? " + boiteNombre.estVide());

        Paire<String, Integer> personne = new Paire<>("Alice", 30);
        Paire<String, Boolean> autre = personne.avecSecond(true);
        System.out.println(personne + " -> " + autre);

        System.out.println("Dernier : " + dernier(List.of("a", "b", "c")));
        System.out.println("Max     : " + maximum(List.of(4, 17, 9)));
        System.out.println("Max mot : " + maximum(List.of("poire", "abricot", "zeste")));

        System.out.println("Somme ints    : " + somme(List.of(1, 2, 3)));
        System.out.println("Somme doubles : " + somme(List.of(1.5, 2.5)));

        List<Number> nombres = new ArrayList<>();
        remplir(nombres, 5);
        afficherTout(nombres);
    }
}

/*
 * À SAVOIR : "effacement de type" (type erasure)
 *  Les génériques n'existent qu'à la compilation. À l'exécution, List<String>
 *  et List<Integer> sont la même classe List. Conséquences :
 *    - impossible d'écrire new T() ou new T[10]
 *    - impossible d'utiliser des primitifs : List<int> -> List<Integer>
 */
