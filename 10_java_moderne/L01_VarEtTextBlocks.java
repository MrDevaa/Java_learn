import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * =============================================================================
 *  CHAPITRE 10.1 — var (Java 10) ET TEXT BLOCKS (Java 15)
 * =============================================================================
 *
 *  ÉVOLUTION DE JAVA : une nouvelle version tous les 6 mois (mars et septembre).
 *  Les versions LTS (Long Term Support) sont celles utilisées en entreprise :
 *      Java 8 (2014) -> 11 (2018) -> 17 (2021) -> 21 (2023) -> 25 (2025)
 *  Ce cours vise Java 25 LTS.
 *
 *  1) var : INFÉRENCE DE TYPE pour les variables LOCALES
 *     Le compilateur devine le type à partir de la valeur. Le typage reste
 *     STATIQUE : var n'est PAS du JavaScript !
 *
 *        var liste = new ArrayList<String>();   // type : ArrayList<String>
 *        liste = 42;                            // ERREUR de compilation
 *
 *     ✔ quand le type est évident à droite du "="
 *     ✘ quand cela rend le code moins lisible (var x = calculer();  -> ???)
 *     Interdit : attributs, paramètres, type de retour, var x; (sans valeur)
 *
 *  2) TEXT BLOCKS : chaînes multilignes entre """ ... """
 *     Idéal pour du JSON, du SQL, du HTML.
 */

public class L01_VarEtTextBlocks {

    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // var
        // ---------------------------------------------------------------------
        var message = "Bonjour";                         // String
        var compteur = 10;                               // int
        var prix = 19.99;                                // double
        var notesParEleve = new HashMap<String, List<Integer>>();   // évite la répétition

        notesParEleve.put("Alice", new ArrayList<>(List.of(15, 17)));
        for (var entree : notesParEleve.entrySet()) {    // très pratique dans les boucles
            System.out.println(entree.getKey() + " -> " + entree.getValue());
        }

        System.out.println(message + " " + compteur + " " + prix);

        // var dans une lambda (Java 11) : utile pour ajouter des annotations
        Map<String, Integer> scores = Map.of("a", 1);
        scores.forEach((var cle, var valeur) -> System.out.println(cle + "=" + valeur));

        // ---------------------------------------------------------------------
        // Text blocks
        // ---------------------------------------------------------------------
        String jsonAncien = "{\n  \"nom\": \"Alice\",\n  \"age\": 30\n}";

        String json = """
                {
                  "nom": "Alice",
                  "age": 30
                }
                """;
        System.out.println(json.equals(jsonAncien + "\n"));     // true : même contenu

        // L'indentation commune est retirée automatiquement.
        String sql = """
                SELECT id, nom, email
                FROM client
                WHERE ville = ?
                ORDER BY nom""";
        System.out.println(sql);

        // Interpolation : formatted() (équivalent de String.format)
        String html = """
                <article>
                    <h1>%s</h1>
                    <p>Prix : %.2f €</p>
                </article>
                """.formatted("Clavier mécanique", 89.9);
        System.out.println(html);

        // \ en fin de ligne : pas de retour à la ligne ; \s : espace conservé
        String uneLigne = """
                Ceci est une très longue phrase \
                écrite sur deux lignes dans le code.""";
        System.out.println(uneLigne);
    }
}
