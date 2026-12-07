import module java.base;     // Java 25 : importe TOUS les packages exportés de java.base

/*
 * =============================================================================
 *  CHAPITRE 10.6 — JAVA 25 : CONSTRUCTEURS FLEXIBLES ET IMPORT DE MODULE
 * =============================================================================
 *
 *  1) IMPORT DE MODULE (JEP 511)
 *        import module java.base;
 *     remplace d'un coup java.util.*, java.io.*, java.time.*, java.util.stream.*...
 *     Pratique pour les scripts et l'apprentissage. Dans un vrai projet, les
 *     imports précis restent plus lisibles.
 *
 *  2) CONSTRUCTEURS FLEXIBLES (JEP 513)
 *     Avant Java 25, super(...) ou this(...) devait être la TOUTE PREMIÈRE
 *     instruction. On ne pouvait donc pas valider les arguments AVANT
 *     d'appeler le constructeur parent.
 *
 *     Désormais, on peut écrire du code avant super(...) — le "prologue" —
 *     à condition de ne pas utiliser "this" (l'objet n'existe pas encore),
 *     sauf pour initialiser ses propres attributs.
 */

public class L06_Java25_ConstructeursFlexiblesEtImportModule {

    static class Personne {
        protected final String nom;

        Personne(String nom) {
            this.nom = nom;
            System.out.println("  Personne construite : " + nom);
        }
    }

    static class Salarie extends Personne {
        private final double salaire;

        Salarie(String nom, double salaire) {
            // ----- PROLOGUE (avant super) : nouveauté Java 25 -----
            if (salaire < 0) {
                throw new IllegalArgumentException("Salaire négatif : " + salaire);
            }
            String nomNormalise = nom.strip().toUpperCase();
            this.salaire = salaire;          // autorisé : initialiser son propre attribut
            // ------------------------------------------------------
            super(nomNormalise);
            // ----- ÉPILOGUE : this est utilisable normalement -----
            System.out.println("  Salarié construit avec " + this.salaire + " €");
        }
    }

    public static void main(String[] args) {
        System.out.println("Création valide :");
        new Salarie("  alice ", 3200);

        System.out.println("Création invalide :");
        try {
            new Salarie("bob", -10);
        } catch (IllegalArgumentException e) {
            // Le constructeur de Personne n'a même pas été appelé !
            System.out.println("  " + e.getMessage());
        }

        // Grâce à "import module java.base", aucun import précis n'est nécessaire :
        List<LocalDate> dates = Stream.of("2026-01-01", "2025-09-16")
                .map(LocalDate::parse)
                .sorted()
                .toList();
        Map<Integer, Long> parAnnee = dates.stream()
                .collect(Collectors.groupingBy(LocalDate::getYear, Collectors.counting()));
        System.out.println(dates + " " + parAnnee);
    }
}
