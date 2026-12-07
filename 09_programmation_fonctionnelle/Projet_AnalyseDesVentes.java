import java.time.LocalDate;
import java.time.Month;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/*
 * =============================================================================
 *  PROJET CHAPITRE 9 — TABLEAU DE BORD D'ANALYSE DES VENTES
 * =============================================================================
 *
 *  À partir d'une liste de ventes, on calcule des indicateurs (KPI) :
 *    - chiffre d'affaires total et par mois
 *    - top 3 des produits
 *    - meilleur vendeur
 *    - ventes filtrées avec des Predicate combinés
 *
 *  Tout est écrit SANS boucle for : uniquement lambdas + streams + Optional.
 *
 *  Lancer :  java Projet_AnalyseDesVentes.java
 */

public class Projet_AnalyseDesVentes {

    public static void main(String[] args) {
        AnalyseurVentes analyseur = new AnalyseurVentes(JeuDeDonnees.ventes());

        System.out.printf("Chiffre d'affaires total : %.2f €%n", analyseur.chiffreAffaires());

        System.out.println("\nCA par mois :");
        analyseur.chiffreAffairesParMois()
                .forEach((mois, ca) -> System.out.printf("  %-10s %10.2f €  %s%n",
                        mois, ca, "█".repeat((int) (ca / 100))));

        System.out.println("\nTop 3 produits (quantité) :");
        analyseur.topProduits(3).forEach(e -> System.out.println("  " + e.getKey() + " : " + e.getValue()));

        analyseur.meilleurVendeur()
                .ifPresent(v -> System.out.println("\nMeilleur vendeur : " + v));

        Predicate<Vente> grosseVente = v -> v.montant() > 300;
        Predicate<Vente> deParis = v -> v.ville().equals("Paris");
        System.out.println("\nGrosses ventes hors Paris :");
        analyseur.filtrer(grosseVente.and(deParis.negate()))
                .forEach(v -> System.out.println("  " + v));
    }
}

// ---------------------------------------------------------------------------
//  Modèle
// ---------------------------------------------------------------------------
record Vente(LocalDate date, String produit, String vendeur, String ville, int quantite, double prixUnitaire) {

    double montant() {
        return quantite * prixUnitaire;
    }

    @Override
    public String toString() {
        return String.format("%s %-10s x%d %-8s %-9s %.2f €", date, produit, quantite, vendeur, ville, montant());
    }
}

// ---------------------------------------------------------------------------
//  Service d'analyse
// ---------------------------------------------------------------------------
class AnalyseurVentes {

    private final List<Vente> ventes;

    AnalyseurVentes(List<Vente> ventes) {
        this.ventes = List.copyOf(ventes);
    }

    double chiffreAffaires() {
        return ventes.stream().mapToDouble(Vente::montant).sum();
    }

    Map<Month, Double> chiffreAffairesParMois() {
        return ventes.stream().collect(Collectors.groupingBy(
                v -> v.date().getMonth(),
                TreeMap::new,
                Collectors.summingDouble(Vente::montant)));
    }

    List<Map.Entry<String, Integer>> topProduits(int n) {
        return ventes.stream()
                .collect(Collectors.groupingBy(Vente::produit, Collectors.summingInt(Vente::quantite)))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(n)
                .toList();
    }

    Optional<String> meilleurVendeur() {
        return ventes.stream()
                .collect(Collectors.groupingBy(Vente::vendeur, Collectors.summingDouble(Vente::montant)))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey);
    }

    List<Vente> filtrer(Predicate<Vente> critere) {
        return ventes.stream()
                .filter(critere)
                .sorted(Comparator.comparing(Vente::date))
                .toList();
    }
}

// ---------------------------------------------------------------------------
//  Données de démonstration
// ---------------------------------------------------------------------------
final class JeuDeDonnees {

    private JeuDeDonnees() { }   // classe utilitaire : pas d'instance

    static List<Vente> ventes() {
        return List.of(
                new Vente(LocalDate.of(2026, 1, 5), "Clavier", "Alice", "Paris", 3, 49.9),
                new Vente(LocalDate.of(2026, 1, 18), "Écran", "Bob", "Lyon", 2, 219.0),
                new Vente(LocalDate.of(2026, 2, 2), "Souris", "Alice", "Paris", 10, 25.5),
                new Vente(LocalDate.of(2026, 2, 14), "Écran", "Chloé", "Lille", 1, 219.0),
                new Vente(LocalDate.of(2026, 2, 20), "Portable", "Bob", "Lyon", 1, 1099.0),
                new Vente(LocalDate.of(2026, 3, 3), "Clavier", "Chloé", "Lille", 5, 49.9),
                new Vente(LocalDate.of(2026, 3, 9), "Portable", "Alice", "Paris", 2, 1099.0),
                new Vente(LocalDate.of(2026, 3, 28), "Souris", "Bob", "Lyon", 4, 25.5));
    }
}
