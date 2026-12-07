import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/*
 * =============================================================================
 *  CHAPITRE 9.3 — L'API STREAM : LES BASES
 * =============================================================================
 *
 *  Un STREAM est un "tapis roulant" de données sur lequel on enchaîne des
 *  traitements, de façon DÉCLARATIVE (on dit QUOI faire, pas COMMENT boucler).
 *
 *      source  ──►  opérations INTERMÉDIAIRES  ──►  opération TERMINALE
 *      liste        filter, map, sorted...           collect, forEach, count...
 *
 *  - Les opérations intermédiaires sont PARESSEUSES (lazy) : rien ne se passe
 *    tant qu'il n'y a pas d'opération terminale.
 *  - Un stream ne MODIFIE PAS la source et ne peut être consommé qu'UNE fois.
 *
 *  Impératif (boucle) :                    Déclaratif (stream) :
 *      List<String> res = new ArrayList<>();   List<String> res = noms.stream()
 *      for (String n : noms)                       .filter(n -> n.length() > 3)
 *          if (n.length() > 3)                     .map(String::toUpperCase)
 *              res.add(n.toUpperCase());           .toList();
 */

public class L03_StreamsBases {

    public static void main(String[] args) {
        List<String> prenoms = List.of("Alice", "Bob", "Chloé", "David", "Eve", "Fanny", "Bob");

        // ---------------------------------------------------------------------
        // 1) filter / map / toList (Java 16+)
        // ---------------------------------------------------------------------
        List<String> longsEnMajuscules = prenoms.stream()
                .filter(p -> p.length() > 3)
                .map(String::toUpperCase)
                .toList();
        System.out.println("Longs en majuscules : " + longsEnMajuscules);

        // ---------------------------------------------------------------------
        // 2) distinct / sorted / limit / skip
        // ---------------------------------------------------------------------
        System.out.println("Distincts triés     : " + prenoms.stream().distinct().sorted().toList());
        System.out.println("Les 3 premiers      : " + prenoms.stream().limit(3).toList());
        System.out.println("Sans les 5 premiers : " + prenoms.stream().skip(5).toList());

        // ---------------------------------------------------------------------
        // 3) Opérations terminales "de recherche"
        // ---------------------------------------------------------------------
        System.out.println("Nombre de 'Bob'      : " + prenoms.stream().filter("Bob"::equals).count());
        System.out.println("Un prénom avec 'e' ? : " + prenoms.stream().anyMatch(p -> p.contains("e")));
        System.out.println("Tous > 2 lettres ?   : " + prenoms.stream().allMatch(p -> p.length() > 2));
        System.out.println("Aucun vide ?         : " + prenoms.stream().noneMatch(String::isEmpty));
        System.out.println("Premier en 'D'       : " + prenoms.stream().filter(p -> p.startsWith("D")).findFirst().orElse("aucun"));

        // ---------------------------------------------------------------------
        // 4) Streams de nombres : IntStream (évite l'autoboxing)
        // ---------------------------------------------------------------------
        System.out.println("Somme 1..100         : " + IntStream.rangeClosed(1, 100).sum());
        System.out.println("Carrés pairs < 10    : " + IntStream.range(0, 10).filter(n -> n % 2 == 0).map(n -> n * n).boxed().toList());
        System.out.println("Stats longueurs      : " + prenoms.stream().mapToInt(String::length).summaryStatistics());

        // ---------------------------------------------------------------------
        // 5) reduce : combiner tous les éléments en un seul
        // ---------------------------------------------------------------------
        int produit = IntStream.rangeClosed(1, 5).reduce(1, (a, b) -> a * b);
        System.out.println("5! = " + produit);
        String initiales = prenoms.stream().map(p -> p.substring(0, 1)).reduce("", String::concat);
        System.out.println("Initiales : " + initiales);

        // ---------------------------------------------------------------------
        // 6) Créer des streams
        // ---------------------------------------------------------------------
        Stream.of("a", "b", "c").forEach(System.out::print);
        System.out.println();
        Stream.iterate(1, n -> n <= 1000, n -> n * 2).forEach(n -> System.out.print(n + " "));
        System.out.println();

        // ---------------------------------------------------------------------
        // 7) flatMap : "aplatir" des listes de listes
        // ---------------------------------------------------------------------
        List<List<String>> equipes = List.of(List.of("Alice", "Bob"), List.of("Chloé"), List.of("David", "Eve"));
        List<String> tousLesMembres = equipes.stream().flatMap(List::stream).toList();
        System.out.println("Tous les membres : " + tousLesMembres);

        // ---------------------------------------------------------------------
        // 8) peek : observer sans modifier (pratique pour comprendre la paresse)
        // ---------------------------------------------------------------------
        prenoms.stream()
                .peek(p -> System.out.print("[vu " + p + "] "))
                .filter(p -> p.startsWith("C"))
                .findFirst()
                .ifPresent(p -> System.out.println("\n-> trouvé " + p + " : les suivants n'ont jamais été lus !"));
    }
}
