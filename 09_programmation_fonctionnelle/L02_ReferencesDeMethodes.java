import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

/*
 * =============================================================================
 *  CHAPITRE 9.2 — LES RÉFÉRENCES DE MÉTHODES ( :: )
 * =============================================================================
 *
 *  Quand une lambda ne fait QU'APPELER une méthode existante, on peut
 *  l'écrire plus simplement avec "::".
 *
 *   Sorte                      Référence             Lambda équivalente
 *   -------------------------  --------------------  ------------------------------
 *   Méthode statique           Integer::parseInt     s -> Integer.parseInt(s)
 *   Méthode d'un objet précis  System.out::println   x -> System.out.println(x)
 *   Méthode d'instance (type)  String::toUpperCase   s -> s.toUpperCase()
 *   Constructeur               ArrayList::new        () -> new ArrayList<>()
 */

public class L02_ReferencesDeMethodes {

    record Ville(String nom, int habitants) {
        static boolean estGrande(Ville v) {
            return v.habitants() > 500_000;
        }
    }

    static class Formateur {
        private final String prefixe;

        Formateur(String prefixe) {
            this.prefixe = prefixe;
        }

        String formater(String texte) {
            return prefixe + texte;
        }
    }

    public static void main(String[] args) {
        List<String> textes = List.of("12", "7", "42");

        // 1) Méthode statique
        Function<String, Integer> convertir = Integer::parseInt;
        int somme = textes.stream().map(convertir).mapToInt(Integer::intValue).sum();
        System.out.println("Somme : " + somme);

        // 2) Méthode d'un objet précis
        Formateur puce = new Formateur("• ");
        textes.stream().map(puce::formater).forEach(System.out::println);

        // 3) Méthode d'instance d'un type quelconque (l'objet = 1er paramètre)
        List.of("java", "spring").stream().map(String::toUpperCase).forEach(System.out::println);
        BiFunction<String, String, Boolean> commencePar = String::startsWith;
        System.out.println("'Quarkus' commence par 'Qu' ? " + commencePar.apply("Quarkus", "Qu"));

        // 4) Constructeur
        Supplier<StringBuilder> fabrique = StringBuilder::new;
        StringBuilder sb = fabrique.get().append("créé par référence de constructeur");
        System.out.println(sb);

        BiFunction<String, Integer, Ville> creerVille = Ville::new;
        List<Ville> villes = List.of(
                creerVille.apply("Paris", 2_100_000),
                creerVille.apply("Annecy", 130_000),
                creerVille.apply("Lyon", 520_000));

        villes.stream()
                .filter(Ville::estGrande)            // méthode statique perso
                .map(Ville::nom)                     // accesseur du record
                .forEach(nom -> System.out.println("Grande ville : " + nom));
    }
}
