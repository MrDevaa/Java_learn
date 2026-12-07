import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/*
 * =============================================================================
 *  CHAPITRE 8.2 — LES LISTES : List, ArrayList, LinkedList
 * =============================================================================
 *
 *  Le "Collections Framework" (java.util) :
 *
 *      Iterable
 *         └── Collection
 *               ├── SequencedCollection (Java 21) ── List  (ordonnée, doublons OK, index)
 *               ├── Set   (pas de doublons)
 *               └── Queue (file d'attente)
 *      Map (clé -> valeur) est à part
 *
 *  Contrairement aux tableaux, une liste a une TAILLE DYNAMIQUE.
 *
 *  ArrayList  : tableau redimensionnable. Accès par index rapide O(1).
 *               -> le choix par DÉFAUT dans 95 % des cas.
 *  LinkedList : liste chaînée. Insertion/suppression en tête rapide.
 *
 *  BONNE PRATIQUE : déclarer avec l'INTERFACE, instancier avec la classe :
 *      List<String> noms = new ArrayList<>();
 *
 *  Listes IMMUABLES (Java 9+) : List.of("a", "b")  -> add() lève une exception
 */

public class L02_ListesArrayListLinkedList {

    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // 1) Créer et remplir
        // ---------------------------------------------------------------------
        List<String> fruits = new ArrayList<>();
        fruits.add("pomme");
        fruits.add("banane");
        fruits.add("cerise");
        fruits.add(1, "kiwi");                    // insertion à l'index 1
        System.out.println("Fruits : " + fruits);

        // ---------------------------------------------------------------------
        // 2) Lire, modifier, chercher
        // ---------------------------------------------------------------------
        System.out.println("Taille     : " + fruits.size());
        System.out.println("Index 0    : " + fruits.get(0));
        System.out.println("Premier    : " + fruits.getFirst());   // Java 21
        System.out.println("Dernier    : " + fruits.getLast());    // Java 21
        fruits.set(0, "poire");
        System.out.println("Contient kiwi ? " + fruits.contains("kiwi"));
        System.out.println("Position de cerise : " + fruits.indexOf("cerise"));

        // ---------------------------------------------------------------------
        // 3) Supprimer
        // ---------------------------------------------------------------------
        fruits.remove("banane");          // par valeur
        fruits.remove(0);                 // par index
        System.out.println("Après suppressions : " + fruits);

        // ---------------------------------------------------------------------
        // 4) Parcourir
        // ---------------------------------------------------------------------
        List<Integer> nombres = new ArrayList<>(List.of(5, 3, 8, 1, 9, 2));

        for (int n : nombres) {                         // for-each (le plus lisible)
            System.out.print(n + " ");
        }
        System.out.println();

        nombres.forEach(n -> System.out.print(n * 10 + " "));   // lambda (chapitre 9)
        System.out.println();

        // Supprimer PENDANT un parcours : utiliser un Iterator ou removeIf
        Iterator<Integer> it = nombres.iterator();
        while (it.hasNext()) {
            if (it.next() < 3) {
                it.remove();
            }
        }
        nombres.removeIf(n -> n == 9);                  // plus simple
        System.out.println("Sans les petits et sans 9 : " + nombres);

        // ---------------------------------------------------------------------
        // 5) Trier
        // ---------------------------------------------------------------------
        List<String> mots = new ArrayList<>(List.of("zèbre", "Arbre", "maison", "chat"));
        Collections.sort(mots);                                   // ordre naturel
        System.out.println("Tri naturel     : " + mots);
        mots.sort(String.CASE_INSENSITIVE_ORDER);
        System.out.println("Sans la casse   : " + mots);
        mots.sort(Comparator.comparing(String::length).reversed());
        System.out.println("Par longueur ↓  : " + mots);
        System.out.println("Inversée        : " + mots.reversed());   // vue inversée, Java 21

        // ---------------------------------------------------------------------
        // 6) LinkedList : ajout/retrait aux extrémités
        // ---------------------------------------------------------------------
        LinkedList<String> historique = new LinkedList<>();
        historique.addFirst("page1");
        historique.addFirst("page2");
        historique.addLast("page0");
        System.out.println("Historique : " + historique);
        System.out.println("Retiré en tête : " + historique.removeFirst());

        // ---------------------------------------------------------------------
        // 7) Listes immuables
        // ---------------------------------------------------------------------
        List<String> jours = List.of("lundi", "mardi");
        try {
            jours.add("mercredi");
        } catch (UnsupportedOperationException e) {
            System.out.println("List.of(...) est immuable !");
        }
        List<String> copieModifiable = new ArrayList<>(jours);
        copieModifiable.add("mercredi");
        System.out.println(copieModifiable);
    }
}
