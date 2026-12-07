import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

/*
 * =============================================================================
 *  CHAPITRE 8.3 — LES ENSEMBLES : Set, HashSet, LinkedHashSet, TreeSet
 * =============================================================================
 *
 *  Un Set ne contient JAMAIS de doublons (au sens de equals/hashCode).
 *
 *  HashSet       : le plus rapide, AUCUN ordre garanti.
 *  LinkedHashSet : garde l'ordre d'INSERTION.
 *  TreeSet       : toujours TRIÉ (éléments Comparable ou Comparator fourni).
 *
 *  ATTENTION : pour mettre vos propres objets dans un HashSet, ils doivent
 *  redéfinir equals() ET hashCode() (les records le font automatiquement).
 */

public class L03_EnsemblesSet {

    record Produit(String reference, String nom) { }   // equals/hashCode générés

    public static void main(String[] args) {

        Set<String> tags = new HashSet<>();
        tags.add("java");
        tags.add("spring");
        boolean ajoute = tags.add("java");               // doublon : ignoré
        System.out.println("Ajout du doublon ? " + ajoute + " -> " + tags);

        // Ordre d'insertion conservé
        Set<String> visites = new LinkedHashSet<>(java.util.List.of("accueil", "produits", "accueil", "panier"));
        System.out.println("Pages visitées (uniques, dans l'ordre) : " + visites);

        // Toujours trié
        TreeSet<Integer> notes = new TreeSet<>(java.util.List.of(12, 5, 18, 12, 9));
        System.out.println("Notes triées : " + notes);
        System.out.println("Plus petite  : " + notes.first() + ", plus grande : " + notes.last());
        System.out.println("Notes >= 10  : " + notes.tailSet(10));

        // ---------------------------------------------------------------------
        // Opérations ensemblistes
        // ---------------------------------------------------------------------
        Set<String> a = new TreeSet<>(Set.of("java", "python", "go"));
        Set<String> b = new TreeSet<>(Set.of("java", "kotlin", "go"));

        Set<String> union = new TreeSet<>(a);
        union.addAll(b);

        Set<String> intersection = new TreeSet<>(a);
        intersection.retainAll(b);

        Set<String> difference = new TreeSet<>(a);
        difference.removeAll(b);

        System.out.println("Union        : " + union);
        System.out.println("Intersection : " + intersection);
        System.out.println("Différence   : " + difference);

        // ---------------------------------------------------------------------
        // Objets personnalisés
        // ---------------------------------------------------------------------
        Set<Produit> catalogue = new HashSet<>();
        catalogue.add(new Produit("P1", "Clavier"));
        catalogue.add(new Produit("P1", "Clavier"));       // égal au précédent
        catalogue.add(new Produit("P2", "Souris"));
        System.out.println("Produits distincts : " + catalogue.size());
    }
}
