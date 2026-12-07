import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/*
 * =============================================================================
 *  CHAPITRE 8.6 — TRIER SES OBJETS : Comparable et Comparator
 * =============================================================================
 *
 *  Comparable<T>  : l'ordre NATUREL, défini DANS la classe.
 *                   int compareTo(T autre)
 *                     < 0  si this vient AVANT autre
 *                     = 0  si égaux
 *                     > 0  si this vient APRÈS autre
 *
 *  Comparator<T>  : un ordre EXTERNE, on peut en créer autant qu'on veut.
 *                   Construction fluide (Java 8+) :
 *                   Comparator.comparing(Etudiant::nom)
 *                             .thenComparing(Etudiant::age)
 *                             .reversed()
 */

public class L06_ComparableEtComparator {

    record Etudiant(String nom, int age, double moyenne) implements Comparable<Etudiant> {

        /** Ordre naturel : par nom alphabétique. */
        @Override
        public int compareTo(Etudiant autre) {
            return this.nom.compareTo(autre.nom);
        }
    }

    public static void main(String[] args) {
        List<Etudiant> promo = new ArrayList<>(List.of(
                new Etudiant("Lucas", 21, 13.5),
                new Etudiant("Emma", 19, 16.0),
                new Etudiant("Hugo", 21, 11.0),
                new Etudiant("Alice", 20, 16.0)));

        promo.sort(null);                              // null = ordre naturel (Comparable)
        afficher("Par nom (ordre naturel)", promo);

        promo.sort(Comparator.comparingDouble(Etudiant::moyenne).reversed());
        afficher("Par moyenne décroissante", promo);

        promo.sort(Comparator.comparingInt(Etudiant::age)
                .thenComparing(Etudiant::nom));
        afficher("Par âge puis par nom", promo);

        // Comparator écrit "à la main" avec une lambda
        Comparator<Etudiant> parLongueurDeNom = (e1, e2) -> Integer.compare(e1.nom().length(), e2.nom().length());
        promo.sort(parLongueurDeNom);
        afficher("Par longueur du nom", promo);

        Etudiant major = promo.stream().max(Comparator.comparingDouble(Etudiant::moyenne)).orElseThrow();
        System.out.println("Major de promo : " + major.nom());
    }

    static void afficher(String titre, List<Etudiant> liste) {
        System.out.println("--- " + titre + " ---");
        liste.forEach(e -> System.out.printf("  %-6s %d ans  %5.1f%n", e.nom(), e.age(), e.moyenne()));
    }
}
