import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

/*
 * =============================================================================
 *  PROJET CHAPITRE 10 — GESTIONNAIRE DE TÂCHES EN JAVA MODERNE
 * =============================================================================
 *
 *  Un mini "Todo / Kanban" en ligne de commande, écrit avec les outils récents :
 *    - records immuables + méthodes "with"
 *    - interface scellée pour le statut d'une tâche + switch exhaustif
 *    - pattern matching avec record patterns et gardes "when"
 *    - java.time pour les échéances
 *    - text block + formatted() pour le rapport
 *    - var, Optional, streams
 *
 *  Commandes (tapez-les au clavier) :
 *    ajouter <jours> <titre>   ex : ajouter 3 Réviser les streams
 *    demarrer <id>
 *    terminer <id>
 *    bloquer <id> <raison>
 *    liste | rapport | quitter
 *
 *  Lancer :  java Projet_GestionnaireDeTaches.java
 */

public class Projet_GestionnaireDeTaches {

    public static void main(String[] args) {
        var tableau = new TableauDeTaches();
        tableau.ajouter("Installer le JDK 25", 0);
        tableau.ajouter("Lire le chapitre sur les records", 2);
        tableau.ajouter("Créer une API Spring Boot", 7);
        tableau.demarrer(2);

        System.out.println(Aide.TEXTE);
        var console = new java.util.Scanner(System.in);
        boolean continuer = true;

        while (continuer) {
            System.out.print("> ");
            if (!console.hasNextLine()) {
                break;                                   // fin de l'entrée (Ctrl+D / Ctrl+Z)
            }
            String ligne = console.nextLine().strip();
            try {
                continuer = new InterpreteurCommandes(tableau).executer(ligne);
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("⚠ " + e.getMessage());
            }
        }
        System.out.println("À bientôt !");
    }
}

// ---------------------------------------------------------------------------
//  Statut : une interface SCELLÉE dont chaque cas porte ses propres données
// ---------------------------------------------------------------------------
sealed interface Statut permits AFaire, EnCours, Bloquee, Terminee { }

record AFaire() implements Statut { }
record EnCours(LocalDate depuis) implements Statut { }
record Bloquee(String raison) implements Statut { }
record Terminee(LocalDate le) implements Statut { }

// ---------------------------------------------------------------------------
//  Tâche : record immuable ; chaque changement crée une nouvelle version
// ---------------------------------------------------------------------------
record Tache(int id, String titre, LocalDate echeance, Statut statut) {

    Tache {
        if (titre == null || titre.isBlank()) {
            throw new IllegalArgumentException("Le titre est obligatoire");
        }
    }

    Tache avecStatut(Statut nouveau) {
        return new Tache(id, titre, echeance, nouveau);
    }

    boolean estEnRetard() {
        return !(statut instanceof Terminee) && echeance.isBefore(LocalDate.now());
    }

    String icone() {
        return switch (statut) {
            case AFaire _ -> "☐";
            case EnCours _ -> "▶";
            case Bloquee _ -> "⛔";
            case Terminee _ -> "✔";
        };
    }

    String description() {
        long jours = ChronoUnit.DAYS.between(LocalDate.now(), echeance);
        String detail = switch (statut) {
            case Bloquee(String raison) -> "bloquée : " + raison;
            case EnCours(LocalDate depuis) -> "en cours depuis " + depuis;
            case Terminee(LocalDate le) -> "terminée le " + le;
            case AFaire _ when jours < 0 -> "EN RETARD de " + (-jours) + " j";
            case AFaire _ when jours == 0 -> "à faire aujourd'hui";
            case AFaire _ -> "à faire dans " + jours + " j";
        };
        return "%s #%d %-35s %s".formatted(icone(), id, titre, detail);
    }
}

// ---------------------------------------------------------------------------
//  Service : contient les règles métier
// ---------------------------------------------------------------------------
class TableauDeTaches {

    private final List<Tache> taches = new ArrayList<>();
    private final AtomicInteger sequence = new AtomicInteger();

    Tache ajouter(String titre, int joursAvantEcheance) {
        var tache = new Tache(sequence.incrementAndGet(), titre,
                LocalDate.now().plusDays(joursAvantEcheance), new AFaire());
        taches.add(tache);
        return tache;
    }

    void demarrer(int id) {
        changerStatut(id, ancien -> switch (ancien) {
            case AFaire _, Bloquee _ -> new EnCours(LocalDate.now());
            case EnCours _ -> throw new IllegalStateException("La tâche #" + id + " est déjà en cours");
            case Terminee _ -> throw new IllegalStateException("La tâche #" + id + " est terminée");
        });
    }

    void terminer(int id) {
        changerStatut(id, ancien -> switch (ancien) {
            case Terminee _ -> throw new IllegalStateException("Déjà terminée");
            default -> new Terminee(LocalDate.now());
        });
    }

    void bloquer(int id, String raison) {
        changerStatut(id, _ -> new Bloquee(raison));
    }

    List<Tache> lister() {
        return taches.stream()
                .sorted(Comparator.comparing(Tache::echeance).thenComparing(Tache::id))
                .toList();
    }

    String rapport() {
        long total = taches.size();
        long terminees = taches.stream().filter(t -> t.statut() instanceof Terminee).count();
        long enRetard = taches.stream().filter(Tache::estEnRetard).count();
        int progression = total == 0 ? 0 : (int) (terminees * 100 / total);

        return """
                ┌──────────── RAPPORT ────────────┐
                  Tâches        : %d
                  Terminées     : %d
                  En retard     : %d
                  Progression   : %s %d %%
                └─────────────────────────────────┘""".formatted(
                total, terminees, enRetard,
                "■".repeat(progression / 10) + "□".repeat(10 - progression / 10), progression);
    }

    private Optional<Tache> trouver(int id) {
        return taches.stream().filter(t -> t.id() == id).findFirst();
    }

    private void changerStatut(int id, java.util.function.UnaryOperator<Statut> transition) {
        Tache actuelle = trouver(id).orElseThrow(() -> new IllegalArgumentException("Aucune tâche #" + id));
        taches.set(taches.indexOf(actuelle), actuelle.avecStatut(transition.apply(actuelle.statut())));
    }
}

// ---------------------------------------------------------------------------
//  Interprète les commandes tapées par l'utilisateur
// ---------------------------------------------------------------------------
class InterpreteurCommandes {

    private final TableauDeTaches tableau;

    InterpreteurCommandes(TableauDeTaches tableau) {
        this.tableau = tableau;
    }

    /** @return false pour quitter le programme */
    boolean executer(String ligne) {
        String[] mots = ligne.split("\\s+", 3);
        switch (mots[0].toLowerCase()) {
            case "ajouter" -> {
                exigerArguments(mots, 3, "ajouter <jours> <titre>");
                var t = tableau.ajouter(mots[2], Integer.parseInt(mots[1]));
                System.out.println("Ajoutée : " + t.description());
            }
            case "demarrer" -> tableau.demarrer(lireId(mots));
            case "terminer" -> tableau.terminer(lireId(mots));
            case "bloquer" -> {
                exigerArguments(mots, 3, "bloquer <id> <raison>");
                tableau.bloquer(lireId(mots), mots[2]);
            }
            case "liste" -> tableau.lister().forEach(t -> System.out.println(t.description()));
            case "rapport" -> System.out.println(tableau.rapport());
            case "quitter" -> { return false; }
            case "" -> { }
            default -> System.out.println(Aide.TEXTE);
        }
        return true;
    }

    private int lireId(String[] mots) {
        exigerArguments(mots, 2, mots[0] + " <id>");
        try {
            return Integer.parseInt(mots[1]);
        } catch (NumberFormatException _) {
            throw new IllegalArgumentException("Identifiant invalide : " + mots[1]);
        }
    }

    private void exigerArguments(String[] mots, int nombre, String usage) {
        if (mots.length < nombre) {
            throw new IllegalArgumentException("Usage : " + usage);
        }
    }
}

final class Aide {
    static final String TEXTE = """
            Commandes : ajouter <jours> <titre> | demarrer <id> | terminer <id>
                        bloquer <id> <raison>   | liste | rapport | quitter""";

    private Aide() { }
}
