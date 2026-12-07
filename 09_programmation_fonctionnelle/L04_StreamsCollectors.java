import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Gatherers;

/*
 * =============================================================================
 *  CHAPITRE 9.4 — STREAMS AVANCÉS : Collectors ET Gatherers
 * =============================================================================
 *
 *  collect(Collectors.xxx) transforme un stream en structure de données :
 *
 *    toList(), toSet(), toMap(clé, valeur)
 *    joining(", ")                    -> une seule String
 *    groupingBy(critère)              -> Map<critère, List<T>>   (comme GROUP BY en SQL)
 *    groupingBy(critère, counting())  -> Map<critère, Long>
 *    partitioningBy(condition)        -> Map<Boolean, List<T>>
 *    averagingDouble, summingInt, maxBy...
 *
 *  NOUVEAU Java 24 : les GATHERERS (stream.gather(...)) = opérations
 *  intermédiaires personnalisables : fenêtres glissantes, regroupements par
 *  paquets, cumul...
 */

public class L04_StreamsCollectors {

    enum Categorie { INFORMATIQUE, MAISON, SPORT }

    record Produit(String nom, Categorie categorie, double prix, int stock) { }

    public static void main(String[] args) {
        List<Produit> produits = List.of(
                new Produit("Clavier", Categorie.INFORMATIQUE, 49.90, 12),
                new Produit("Écran", Categorie.INFORMATIQUE, 219.00, 3),
                new Produit("Souris", Categorie.INFORMATIQUE, 25.50, 0),
                new Produit("Lampe", Categorie.MAISON, 35.00, 8),
                new Produit("Tapis", Categorie.MAISON, 89.00, 2),
                new Produit("Ballon", Categorie.SPORT, 19.99, 25),
                new Produit("Raquette", Categorie.SPORT, 120.00, 4));

        // joining
        String noms = produits.stream().map(Produit::nom).collect(Collectors.joining(", ", "[", "]"));
        System.out.println("Noms : " + noms);

        // toMap
        Map<String, Double> prixParNom = produits.stream()
                .collect(Collectors.toMap(Produit::nom, Produit::prix));
        System.out.println("Prix de l'écran : " + prixParNom.get("Écran"));

        // groupingBy
        Map<Categorie, List<String>> nomsParCategorie = produits.stream()
                .collect(Collectors.groupingBy(Produit::categorie, TreeMap::new,
                        Collectors.mapping(Produit::nom, Collectors.toList())));
        System.out.println("Par catégorie : " + nomsParCategorie);

        Map<Categorie, Long> nombreParCategorie = produits.stream()
                .collect(Collectors.groupingBy(Produit::categorie, Collectors.counting()));
        System.out.println("Nombre par catégorie : " + nombreParCategorie);

        Map<Categorie, Double> prixMoyen = produits.stream()
                .collect(Collectors.groupingBy(Produit::categorie, Collectors.averagingDouble(Produit::prix)));
        prixMoyen.forEach((cat, moy) -> System.out.printf("  Prix moyen %-12s : %.2f €%n", cat, moy));

        // partitioningBy
        Map<Boolean, List<String>> enStock = produits.stream()
                .collect(Collectors.partitioningBy(p -> p.stock() > 0,
                        Collectors.mapping(Produit::nom, Collectors.toList())));
        System.out.println("En stock     : " + enStock.get(true));
        System.out.println("En rupture   : " + enStock.get(false));

        // Valeur totale du stock
        double valeurStock = produits.stream().mapToDouble(p -> p.prix() * p.stock()).sum();
        System.out.printf("Valeur du stock : %.2f €%n", valeurStock);

        Set<Categorie> categoriesCheres = produits.stream()
                .filter(p -> p.prix() > 100)
                .map(Produit::categorie)
                .collect(Collectors.toSet());
        System.out.println("Catégories avec un produit > 100 € : " + categoriesCheres);

        // ---------------------------------------------------------------------
        // Gatherers (Java 24+)
        // ---------------------------------------------------------------------
        List<Integer> mesures = List.of(3, 5, 8, 2, 9, 4, 7);

        // Paquets de 3 : [[3, 5, 8], [2, 9, 4], [7]]
        System.out.println("Paquets de 3      : " + mesures.stream().gather(Gatherers.windowFixed(3)).toList());

        // Fenêtres glissantes de 2 : [[3, 5], [5, 8], [8, 2]...]
        System.out.println("Fenêtres de 2     : " + mesures.stream().gather(Gatherers.windowSliding(2)).toList());

        // Cumul progressif : [3, 8, 16, 18, ...]
        System.out.println("Somme cumulée     : " + mesures.stream()
                .gather(Gatherers.scan(() -> 0, Integer::sum)).toList());
    }
}
