import java.util.ArrayDeque;
import java.util.Deque;
import java.util.PriorityQueue;
import java.util.Queue;

/*
 * =============================================================================
 *  CHAPITRE 8.5 — FILES (Queue), PILES (Deque) ET FILES DE PRIORITÉ
 * =============================================================================
 *
 *  FILE  (FIFO : premier entré, premier sorti) : comme une file au guichet.
 *        offer() ajoute à la fin, poll() retire au début, peek() regarde.
 *
 *  PILE  (LIFO : dernier entré, premier sorti) : comme une pile d'assiettes.
 *        push() empile, pop() dépile, peek() regarde le sommet.
 *        -> Utilisez ArrayDeque (la vieille classe Stack est déconseillée).
 *
 *  FILE DE PRIORITÉ : poll() renvoie toujours le PLUS PETIT élément
 *        (ou selon un Comparator).
 */

public class L05_FilesEtPiles {

    record Tache(String nom, int priorite) { }

    public static void main(String[] args) {

        // File FIFO
        Queue<String> fileImpression = new ArrayDeque<>();
        fileImpression.offer("rapport.pdf");
        fileImpression.offer("facture.pdf");
        fileImpression.offer("photo.png");
        while (!fileImpression.isEmpty()) {
            System.out.println("Impression de " + fileImpression.poll());
        }

        // Pile LIFO : bouton "Annuler" d'un éditeur
        Deque<String> annulations = new ArrayDeque<>();
        annulations.push("taper 'Bonjour'");
        annulations.push("mettre en gras");
        annulations.push("supprimer une ligne");
        System.out.println("Annuler : " + annulations.pop());
        System.out.println("Annuler : " + annulations.pop());
        System.out.println("Prochaine annulation : " + annulations.peek());

        // Application classique d'une pile : vérifier les parenthèses
        for (String expr : new String[]{"(a[b]{c})", "(a[b)]", "((a)"}) {
            System.out.println(expr + " équilibrée ? " + estEquilibree(expr));
        }

        // File de priorité : la plus petite priorité sort en premier
        PriorityQueue<Tache> taches = new PriorityQueue<>(
                java.util.Comparator.comparingInt(Tache::priorite));
        taches.add(new Tache("Répondre aux mails", 3));
        taches.add(new Tache("Corriger le bug en production", 1));
        taches.add(new Tache("Réunion d'équipe", 2));
        while (!taches.isEmpty()) {
            System.out.println("-> " + taches.poll().nom());
        }
    }

    static boolean estEquilibree(String expression) {
        Deque<Character> pile = new ArrayDeque<>();
        for (char c : expression.toCharArray()) {
            switch (c) {
                case '(', '[', '{' -> pile.push(c);
                case ')', ']', '}' -> {
                    if (pile.isEmpty()) return false;
                    char ouvrante = pile.pop();
                    boolean correspond = (c == ')' && ouvrante == '(')
                            || (c == ']' && ouvrante == '[')
                            || (c == '}' && ouvrante == '{');
                    if (!correspond) return false;
                }
                default -> { }    // autre caractère : on l'ignore
            }
        }
        return pile.isEmpty();
    }
}
