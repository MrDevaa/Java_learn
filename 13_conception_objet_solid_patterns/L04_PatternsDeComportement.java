import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/*
 * =============================================================================
 *  CHAPITRE 13.4 — DESIGN PATTERNS DE COMPORTEMENT : Strategy, Observer, Template Method
 * =============================================================================
 *
 *  STRATEGY        : choisir un ALGORITHME à l'exécution (interchangeable).
 *                    En Java moderne, une stratégie est souvent... une lambda !
 *  OBSERVER        : des objets s'ABONNENT aux événements d'un autre
 *                    (listeners d'interface graphique, événements Spring).
 *  TEMPLATE METHOD : une classe mère fixe les ÉTAPES d'un algorithme,
 *                    les sous-classes en personnalisent certaines.
 */

public class L04_PatternsDeComportement {

    // =========================================================================
    // STRATEGY
    // =========================================================================
    @FunctionalInterface
    interface StrategieLivraison {
        double cout(double poidsKg);
    }

    static final Map<String, StrategieLivraison> STRATEGIES = Map.of(
            "standard", poids -> 4.90 + poids * 0.5,
            "express", poids -> 12.00 + poids * 1.2,
            "retrait", poids -> 0.0);

    static class Panier {
        private final double poids;
        private StrategieLivraison livraison = STRATEGIES.get("standard");

        Panier(double poids) { this.poids = poids; }

        void choisirLivraison(StrategieLivraison strategie) { this.livraison = strategie; }

        double fraisDePort() { return livraison.cout(poids); }
    }

    // =========================================================================
    // OBSERVER
    // =========================================================================
    record EvenementStock(String produit, int quantite) { }

    static class Entrepot {
        private final List<Consumer<EvenementStock>> abonnes = new ArrayList<>();

        void abonner(Consumer<EvenementStock> abonne) {
            abonnes.add(abonne);
        }

        void mettreAJour(String produit, int quantite) {
            EvenementStock evt = new EvenementStock(produit, quantite);
            abonnes.forEach(a -> a.accept(evt));          // on prévient tout le monde
        }
    }

    // =========================================================================
    // TEMPLATE METHOD
    // =========================================================================
    abstract static class ExportDonnees {

        /** La "méthode modèle" : final, l'ordre des étapes ne change jamais. */
        final String exporter(List<String> lignes) {
            StringBuilder sb = new StringBuilder(entete());
            lignes.forEach(l -> sb.append(formaterLigne(l)));
            return sb.append(pied()).toString();
        }

        protected abstract String entete();
        protected abstract String formaterLigne(String ligne);
        protected String pied() { return ""; }      // étape facultative ("hook")
    }

    static class ExportCsv extends ExportDonnees {
        protected String entete() { return "valeur\n"; }
        protected String formaterLigne(String l) { return l + "\n"; }
    }

    static class ExportHtml extends ExportDonnees {
        protected String entete() { return "<ul>\n"; }
        protected String formaterLigne(String l) { return "  <li>" + l + "</li>\n"; }
        @Override protected String pied() { return "</ul>"; }
    }

    public static void main(String[] args) {
        System.out.println("Strategy :");
        Panier panier = new Panier(3.0);
        for (var entree : STRATEGIES.entrySet()) {
            panier.choisirLivraison(entree.getValue());
            System.out.printf("  %-8s : %.2f €%n", entree.getKey(), panier.fraisDePort());
        }

        System.out.println("Observer :");
        Entrepot entrepot = new Entrepot();
        entrepot.abonner(e -> System.out.println("  [Site web] " + e.produit() + " : " + e.quantite() + " dispo"));
        entrepot.abonner(e -> {
            if (e.quantite() < 5) {
                System.out.println("  [Achats] Recommander " + e.produit() + " !");
            }
        });
        entrepot.mettreAJour("Clavier", 12);
        entrepot.mettreAJour("Souris", 2);

        System.out.println("Template Method :");
        List<String> donnees = List.of("Java", "Spring", "Quarkus");
        System.out.println(new ExportCsv().exporter(donnees));
        System.out.println(new ExportHtml().exporter(donnees));
    }
}
