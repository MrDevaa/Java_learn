import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

/*
 * =============================================================================
 *  CHAPITRE 9.1 — LES LAMBDAS ET LES INTERFACES FONCTIONNELLES
 * =============================================================================
 *
 *  Une LAMBDA est une fonction anonyme qu'on peut stocker dans une variable
 *  ou passer en paramètre :
 *
 *      (paramètres) -> expression
 *      (paramètres) -> { instructions; return valeur; }
 *
 *      x -> x * 2                    // un paramètre : parenthèses facultatives
 *      (a, b) -> a + b               // deux paramètres
 *      () -> "Bonjour"               // aucun paramètre
 *
 *  Le TYPE d'une lambda est une INTERFACE FONCTIONNELLE : une interface avec
 *  UNE SEULE méthode abstraite (annotation @FunctionalInterface).
 *
 *  Les principales (java.util.function) :
 *  ┌──────────────────┬─────────────────────┬───────────────────────────────┐
 *  │ Interface        │ Méthode             │ Rôle                          │
 *  ├──────────────────┼─────────────────────┼───────────────────────────────┤
 *  │ Predicate<T>     │ boolean test(T)     │ tester une condition          │
 *  │ Function<T,R>    │ R apply(T)          │ transformer T en R            │
 *  │ Consumer<T>      │ void accept(T)      │ consommer (afficher, stocker) │
 *  │ Supplier<T>      │ T get()             │ fournir une valeur            │
 *  │ UnaryOperator<T> │ T apply(T)          │ T -> T                        │
 *  │ BinaryOperator<T>│ T apply(T, T)       │ (T, T) -> T                   │
 *  │ BiFunction<T,U,R>│ R apply(T, U)       │ (T, U) -> R                   │
 *  └──────────────────┴─────────────────────┴───────────────────────────────┘
 */

public class L01_Lambdas {

    // -------------------------------------------------------------------------
    // Notre propre interface fonctionnelle
    // -------------------------------------------------------------------------
    @FunctionalInterface
    interface OperationMath {
        double calculer(double a, double b);
    }

    static double appliquer(double a, double b, OperationMath op) {
        return op.calculer(a, b);
    }

    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // 1) Avant (classe anonyme) vs maintenant (lambda)
        // ---------------------------------------------------------------------
        OperationMath additionAncienne = new OperationMath() {
            @Override
            public double calculer(double a, double b) {
                return a + b;
            }
        };
        OperationMath addition = (a, b) -> a + b;          // même chose, en une ligne

        System.out.println(additionAncienne.calculer(2, 3) + " = " + addition.calculer(2, 3));
        System.out.println("Puissance : " + appliquer(2, 10, Math::pow));
        System.out.println("Maximum   : " + appliquer(7, 4, (a, b) -> a > b ? a : b));

        // ---------------------------------------------------------------------
        // 2) Les interfaces standard
        // ---------------------------------------------------------------------
        Predicate<String> estLong = s -> s.length() > 5;
        Predicate<String> commenceParA = s -> s.startsWith("A");
        System.out.println("'Anticonstitutionnel' long ET commence par A ? "
                + estLong.and(commenceParA).test("Anticonstitutionnel"));
        System.out.println("'Bob' NON long ? " + estLong.negate().test("Bob"));

        Function<String, Integer> longueur = String::length;
        Function<Integer, Integer> doubler = n -> n * 2;
        System.out.println("Longueur puis double : " + longueur.andThen(doubler).apply("Java"));

        Consumer<String> afficher = s -> System.out.println("» " + s);
        afficher.accept("Consumer en action");

        Supplier<Double> aleatoire = Math::random;
        System.out.printf("Nombre aléatoire : %.3f%n", aleatoire.get());

        UnaryOperator<String> majuscules = String::toUpperCase;
        BinaryOperator<Integer> multiplier = (a, b) -> a * b;
        BiFunction<String, Integer, String> repeter = String::repeat;
        System.out.println(majuscules.apply("lambda") + " " + multiplier.apply(6, 7) + " " + repeter.apply("ha", 3));

        // ---------------------------------------------------------------------
        // 3) Lambda avec bloc d'instructions
        // ---------------------------------------------------------------------
        Function<Double, String> mention = note -> {
            if (note >= 16) return "Très bien";
            if (note >= 14) return "Bien";
            if (note >= 10) return "Passable";
            return "Insuffisant";
        };
        System.out.println("15.5 -> " + mention.apply(15.5));

        // ---------------------------------------------------------------------
        // 4) Capture de variables : elles doivent être "effectivement final"
        // ---------------------------------------------------------------------
        double tauxTva = 0.20;                    // jamais modifiée ensuite
        Function<Double, Double> prixTtc = ht -> ht * (1 + tauxTva);
        System.out.println("100 € HT = " + prixTtc.apply(100.0) + " € TTC");
        // tauxTva = 0.055;   // ERREUR : la lambda ne compilerait plus
    }
}
