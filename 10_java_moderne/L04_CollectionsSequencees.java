import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.SequencedCollection;
import java.util.SequencedMap;

/*
 * =============================================================================
 *  CHAPITRE 10.4 — LES COLLECTIONS SÉQUENCÉES (Java 21)
 * =============================================================================
 *
 *  Avant Java 21, obtenir le dernier élément dépendait du type :
 *      liste.get(liste.size() - 1)       deque.getLast()       ??? pour un LinkedHashSet
 *
 *  Java 21 ajoute des interfaces communes pour les collections ORDONNÉES :
 *      SequencedCollection : getFirst(), getLast(), addFirst(), addLast(),
 *                            removeFirst(), removeLast(), reversed()
 *      SequencedMap        : firstEntry(), lastEntry(), pollFirstEntry(),
 *                            putFirst(), putLast(), reversed()
 *
 *  Implémentées par : List, Deque, LinkedHashSet, TreeSet, LinkedHashMap, TreeMap.
 */

public class L04_CollectionsSequencees {

    /** Fonctionne avec N'IMPORTE QUELLE collection ordonnée. */
    static <T> String extremites(SequencedCollection<T> collection) {
        return "premier = " + collection.getFirst() + ", dernier = " + collection.getLast();
    }

    public static void main(String[] args) {
        List<String> liste = new ArrayList<>(List.of("b", "c"));
        liste.addFirst("a");
        liste.addLast("d");
        System.out.println(liste + " -> " + extremites(liste));
        System.out.println("Vue inversée : " + liste.reversed());

        LinkedHashSet<String> etapes = new LinkedHashSet<>(List.of("commande", "paiement", "livraison"));
        System.out.println(extremites(etapes));

        SequencedMap<String, Integer> classement = new LinkedHashMap<>();
        classement.put("Alice", 120);
        classement.put("Bob", 95);
        classement.putFirst("Chloé", 150);           // insère en tête
        System.out.println("Classement : " + classement);
        System.out.println("Premier : " + classement.firstEntry());
        System.out.println("Dernier : " + classement.lastEntry());
        System.out.println("Inversé : " + classement.reversed());
    }
}
