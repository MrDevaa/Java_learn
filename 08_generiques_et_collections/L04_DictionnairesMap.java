import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/*
 * =============================================================================
 *  CHAPITRE 8.4 — LES DICTIONNAIRES : Map, HashMap, LinkedHashMap, TreeMap
 * =============================================================================
 *
 *  Une Map associe des CLÉS (uniques) à des VALEURS :
 *      "FR" -> "France",  "DE" -> "Allemagne"
 *
 *  HashMap       : rapide, pas d'ordre.
 *  LinkedHashMap : ordre d'insertion.
 *  TreeMap       : clés triées.
 *  Map.of(...)   : map immuable (Java 9+).
 */

public class L04_DictionnairesMap {

    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // 1) Opérations de base
        // ---------------------------------------------------------------------
        Map<String, Integer> stock = new HashMap<>();
        stock.put("pomme", 10);
        stock.put("banane", 5);
        stock.put("pomme", 12);                   // même clé : la valeur est REMPLACÉE

        System.out.println("Stock pommes : " + stock.get("pomme"));
        System.out.println("Stock kiwis  : " + stock.get("kiwi"));                 // null
        System.out.println("Kiwis (défaut 0) : " + stock.getOrDefault("kiwi", 0));
        System.out.println("Contient banane ? " + stock.containsKey("banane"));
        stock.remove("banane");
        System.out.println(stock);

        // ---------------------------------------------------------------------
        // 2) Parcourir une Map
        // ---------------------------------------------------------------------
        Map<String, String> capitales = new TreeMap<>(Map.of(
                "France", "Paris",
                "Italie", "Rome",
                "Espagne", "Madrid"));

        for (Map.Entry<String, String> entree : capitales.entrySet()) {
            System.out.println(entree.getKey() + " -> " + entree.getValue());
        }
        capitales.forEach((pays, ville) -> System.out.println(pays + " : " + ville));
        System.out.println("Pays : " + capitales.keySet() + " | Villes : " + capitales.values());

        // ---------------------------------------------------------------------
        // 3) Méthodes modernes très pratiques (Java 8+)
        // ---------------------------------------------------------------------
        String texte = "le chat et le chien et le lapin";
        Map<String, Integer> occurrences = new LinkedHashMap<>();
        for (String mot : texte.split(" ")) {
            occurrences.merge(mot, 1, Integer::sum);     // ajoute 1, ou crée à 1
        }
        System.out.println("Occurrences : " + occurrences);

        // Regrouper : computeIfAbsent crée la liste si elle n'existe pas encore
        Map<Character, List<String>> parInitiale = new TreeMap<>();
        for (String prenom : List.of("Alice", "Bob", "Anna", "Bruno", "Chloé")) {
            parInitiale.computeIfAbsent(prenom.charAt(0), k -> new java.util.ArrayList<>()).add(prenom);
        }
        System.out.println("Par initiale : " + parInitiale);

        stock.putIfAbsent("orange", 7);
        stock.computeIfPresent("pomme", (cle, valeur) -> valeur - 2);
        System.out.println("Stock final : " + stock);

        // ---------------------------------------------------------------------
        // 4) TreeMap : fonctions de navigation
        // ---------------------------------------------------------------------
        TreeMap<Integer, String> mentions = new TreeMap<>(Map.of(
                0, "Insuffisant", 10, "Passable", 12, "Assez bien", 14, "Bien", 16, "Très bien"));
        for (int note : new int[]{8, 11, 15, 19}) {
            System.out.println(note + "/20 -> " + mentions.floorEntry(note).getValue());
        }
    }
}
