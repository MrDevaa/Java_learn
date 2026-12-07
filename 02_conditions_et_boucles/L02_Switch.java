/*
 * =============================================================================
 *  CHAPITRE 2.2 — LE SWITCH (classique, expressions, pattern matching)
 * =============================================================================
 *
 *  Le switch compare UNE valeur à plusieurs cas possibles.
 *  Types acceptés : int, char, byte, short, String, enum (et objets avec les
 *  patterns depuis Java 21).
 *
 *  1. Switch CLASSIQUE (ancien style) : attention à ne pas oublier "break"
 *  2. Switch avec FLÈCHES ->  (Java 14+) : pas de break, plus sûr
 *  3. Switch EXPRESSION (Java 14+) : renvoie une valeur
 *  4. Pattern matching (Java 21) : switch sur le TYPE d'un objet
 */

public class L02_Switch {

    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // 1) Switch classique
        // ---------------------------------------------------------------------
        int jour = 3;
        switch (jour) {
            case 1:
                System.out.println("Lundi");
                break;              // sans break, on continue dans le case suivant !
            case 2:
                System.out.println("Mardi");
                break;
            case 3:
                System.out.println("Mercredi");
                break;
            default:                // si aucun cas ne correspond
                System.out.println("Autre jour");
        }

        // Le "fall-through" (oubli de break) peut être volontaire : regrouper des cas
        char lettre = 'e';
        switch (lettre) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
            case 'y':
                System.out.println(lettre + " est une voyelle");
                break;
            default:
                System.out.println(lettre + " est une consonne");
        }

        // ---------------------------------------------------------------------
        // 2) Switch avec flèches (Java 14+) : pas de break, plusieurs valeurs par case
        // ---------------------------------------------------------------------
        String fruit = "pomme";
        switch (fruit) {
            case "pomme", "poire" -> System.out.println("Fruit du verger");
            case "banane", "mangue" -> System.out.println("Fruit exotique");
            default -> System.out.println("Fruit inconnu");
        }

        // ---------------------------------------------------------------------
        // 3) Switch expression : renvoie une valeur
        // ---------------------------------------------------------------------
        int numero = 6;
        String nomJour = switch (numero) {
            case 1 -> "Lundi";
            case 2 -> "Mardi";
            case 3 -> "Mercredi";
            case 4 -> "Jeudi";
            case 5 -> "Vendredi";
            case 6, 7 -> "Week-end";
            default -> "Numéro invalide";
        };
        System.out.println(numero + " -> " + nomJour);

        // Avec un bloc de plusieurs instructions : "yield" renvoie la valeur
        int mois = 2;
        int nbJours = switch (mois) {
            case 4, 6, 9, 11 -> 30;
            case 2 -> {
                int annee = 2024;
                boolean bissextile = (annee % 4 == 0 && annee % 100 != 0) || annee % 400 == 0;
                yield bissextile ? 29 : 28;
            }
            default -> 31;
        };
        System.out.println("Le mois " + mois + " a " + nbJours + " jours");

        // ---------------------------------------------------------------------
        // 4) Calculatrice avec switch expression
        // ---------------------------------------------------------------------
        double a = 12, b = 4;
        char op = '*';
        double resultat = switch (op) {
            case '+' -> a + b;
            case '-' -> a - b;
            case '*' -> a * b;
            case '/' -> a / b;
            default -> throw new IllegalArgumentException("Opérateur inconnu : " + op);
        };
        System.out.println(a + " " + op + " " + b + " = " + resultat);

        // ---------------------------------------------------------------------
        // 5) Pattern matching dans le switch (Java 21) : selon le TYPE
        // ---------------------------------------------------------------------
        Object[] valeurs = {42, "Bonjour", 3.14, true, null};
        for (Object v : valeurs) {
            String description = switch (v) {
                case null -> "valeur nulle";
                case Integer i when i > 10 -> "grand entier " + i;     // "when" = condition (garde)
                case Integer i -> "petit entier " + i;
                case String s -> "texte de " + s.length() + " caractères";
                case Double d -> "décimal " + d;
                default -> "autre type : " + v.getClass().getSimpleName();
            };
            System.out.println(description);
        }
    }
}

/*
 * EXERCICES
 *  1. Avec un switch expression, convertissez une note (A, B, C, D, F) en
 *     appréciation.
 *  2. Écrivez un menu (1. Jouer  2. Options  3. Quitter) avec un switch.
 */
