/*
 * =============================================================================
 *  CHAPITRE 6.8 — CLASSES ET INTERFACES SCELLÉES (sealed, Java 17+)
 * =============================================================================
 *
 *  Par défaut, n'importe qui peut hériter d'une classe (sauf si elle est final).
 *  Une classe ou interface SCELLÉE (sealed) choisit EXACTEMENT ses
 *  sous-classes autorisées avec "permits".
 *
 *      sealed interface Forme permits Cercle, Carre { }
 *
 *  Chaque sous-classe autorisée doit être :
 *      final      -> plus aucune sous-classe
 *      sealed     -> à son tour limitée
 *      non-sealed -> ouverte à nouveau à tous
 *  (Les records sont implicitement final : parfaits pour ça.)
 *
 *  Intérêt : le compilateur CONNAÎT toutes les sous-classes possibles.
 *  Un switch avec pattern matching peut alors être EXHAUSTIF sans "default" :
 *  si on ajoute une nouvelle sous-classe, le compilateur signale tous les
 *  switch à mettre à jour. C'est le "data-oriented programming" moderne.
 */

public class L08_ClassesScellees {

    // -------------------------------------------------------------------------
    // Une expression mathématique : un nombre, une addition ou une multiplication
    // -------------------------------------------------------------------------
    sealed interface Expression permits Nombre, Addition, Multiplication, Negation { }

    record Nombre(double valeur) implements Expression { }
    record Addition(Expression gauche, Expression droite) implements Expression { }
    record Multiplication(Expression gauche, Expression droite) implements Expression { }
    record Negation(Expression expr) implements Expression { }

    /** Évalue l'expression. Pas de default : le switch couvre tous les cas permis. */
    static double evaluer(Expression e) {
        return switch (e) {
            case Nombre n -> n.valeur();
            case Addition a -> evaluer(a.gauche()) + evaluer(a.droite());
            case Multiplication m -> evaluer(m.gauche()) * evaluer(m.droite());
            case Negation(Expression interne) -> -evaluer(interne);   // record pattern (Java 21)
        };
    }

    static String afficher(Expression e) {
        return switch (e) {
            case Nombre n -> String.valueOf(n.valeur());
            case Addition(Expression g, Expression d) -> "(" + afficher(g) + " + " + afficher(d) + ")";
            case Multiplication(Expression g, Expression d) -> afficher(g) + " × " + afficher(d);
            case Negation(Expression x) -> "-" + afficher(x);
        };
    }

    // -------------------------------------------------------------------------
    // Classes scellées "classiques" avec final / non-sealed
    // -------------------------------------------------------------------------
    static sealed abstract class Compte permits CompteCourant, CompteEpargne { }

    static final class CompteCourant extends Compte { }

    static non-sealed class CompteEpargne extends Compte { }   // ouvert : on peut l'étendre

    static class LivretA extends CompteEpargne { }              // autorisé grâce à non-sealed

    // static class CompteFrauduleux extends Compte { }       // ERREUR : pas dans permits

    // -------------------------------------------------------------------------
    // Résultat d'une opération : succès ou échec
    // -------------------------------------------------------------------------
    sealed interface Resultat permits Succes, Echec { }
    record Succes(String donnees) implements Resultat { }
    record Echec(String erreur, int code) implements Resultat { }

    static Resultat chargerProfil(int id) {
        return (id > 0) ? new Succes("Profil n°" + id) : new Echec("Identifiant invalide", 400);
    }

    public static void main(String[] args) {
        // (2 + 3) × 4  puis  -(10)
        Expression expr = new Multiplication(
                new Addition(new Nombre(2), new Nombre(3)),
                new Nombre(4));
        System.out.println(afficher(expr) + " = " + evaluer(expr));

        Expression neg = new Negation(new Addition(new Nombre(7), new Nombre(3)));
        System.out.println(afficher(neg) + " = " + evaluer(neg));

        for (int id : new int[]{42, -1}) {
            String message = switch (chargerProfil(id)) {
                case Succes s -> "OK : " + s.donnees();
                case Echec(String erreur, int code) -> "Erreur " + code + " : " + erreur;
            };
            System.out.println(message);
        }

        Compte c = new LivretA();
        String type = switch (c) {
            case CompteCourant cc -> "compte courant";
            case CompteEpargne ce -> "compte épargne (" + ce.getClass().getSimpleName() + ")";
        };
        System.out.println(type);
    }
}
