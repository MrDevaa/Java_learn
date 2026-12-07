import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

/*
 * =============================================================================
 *  PROJET CHAPITRE 7 — VALIDATEUR DE FORMULAIRE D'INSCRIPTION
 * =============================================================================
 *
 *  Objectif : valider des inscriptions et produire des messages d'erreur clairs.
 *
 *  Notions utilisées :
 *    - exceptions personnalisées (hiérarchie)
 *    - throw / try / catch / multi-catch
 *    - accumulation de plusieurs erreurs dans une seule exception
 *    - record pour les données validées
 *
 *  Lancer :  java Projet_ValidateurInscription.java
 */

public class Projet_ValidateurInscription {

    public static void main(String[] args) {
        ServiceInscription service = new ServiceInscription();

        FormulaireInscription[] formulaires = {
            new FormulaireInscription("alice", "alice@mail.fr", "Secret123!", "1995-04-12"),
            new FormulaireInscription("b", "bob-mail.fr", "123", "2015-01-01"),
            new FormulaireInscription("charlie", "charlie@mail.fr", "MotDePasse1!", "12/05/1990"),
            new FormulaireInscription("alice", "autre@mail.fr", "Secret123!", "1990-01-01"),
        };

        for (FormulaireInscription f : formulaires) {
            System.out.println("\nInscription de '" + f.pseudo() + "'...");
            try {
                Utilisateur u = service.inscrire(f);
                System.out.println("  ✔ Bienvenue " + u.pseudo() + " (" + u.age() + " ans)");
            } catch (FormulaireInvalideException e) {
                System.out.println("  ✘ " + e.getMessage());
                e.getErreurs().forEach(err -> System.out.println("     - " + err));
            } catch (PseudoDejaPrisException e) {
                System.out.println("  ✘ " + e.getMessage());
            }
        }
    }
}

// ---------------------------------------------------------------------------
//  Données
// ---------------------------------------------------------------------------
record FormulaireInscription(String pseudo, String email, String motDePasse, String dateNaissance) { }

record Utilisateur(String pseudo, String email, int age) { }

// ---------------------------------------------------------------------------
//  Exceptions métier
// ---------------------------------------------------------------------------
class InscriptionException extends RuntimeException {
    InscriptionException(String message) {
        super(message);
    }
}

class FormulaireInvalideException extends InscriptionException {
    private final List<String> erreurs;

    FormulaireInvalideException(List<String> erreurs) {
        super("Formulaire invalide (" + erreurs.size() + " erreur(s))");
        this.erreurs = List.copyOf(erreurs);     // copie immuable
    }

    List<String> getErreurs() {
        return erreurs;
    }
}

class PseudoDejaPrisException extends InscriptionException {
    PseudoDejaPrisException(String pseudo) {
        super("Le pseudo '" + pseudo + "' est déjà utilisé");
    }
}

// ---------------------------------------------------------------------------
//  Service
// ---------------------------------------------------------------------------
class ServiceInscription {

    private static final int AGE_MINIMUM = 15;
    private final List<Utilisateur> utilisateurs = new ArrayList<>();

    public Utilisateur inscrire(FormulaireInscription f) {
        List<String> erreurs = new ArrayList<>();

        if (f.pseudo() == null || f.pseudo().length() < 3) {
            erreurs.add("Le pseudo doit contenir au moins 3 caractères");
        }
        if (f.email() == null || !f.email().matches("[\\w.+-]+@[\\w-]+\\.[a-z]{2,}")) {
            erreurs.add("L'email n'est pas valide");
        }
        if (!motDePasseRobuste(f.motDePasse())) {
            erreurs.add("Mot de passe : 8 caractères min., une majuscule, un chiffre");
        }

        int age = -1;
        try {
            age = Period.between(LocalDate.parse(f.dateNaissance()), LocalDate.now()).getYears();
            if (age < AGE_MINIMUM) {
                erreurs.add("Âge minimum : " + AGE_MINIMUM + " ans");
            }
        } catch (DateTimeParseException | NullPointerException e) {
            erreurs.add("Date de naissance attendue au format AAAA-MM-JJ");
        }

        if (!erreurs.isEmpty()) {
            throw new FormulaireInvalideException(erreurs);
        }

        boolean dejaPris = utilisateurs.stream().anyMatch(u -> u.pseudo().equalsIgnoreCase(f.pseudo()));
        if (dejaPris) {
            throw new PseudoDejaPrisException(f.pseudo());
        }

        Utilisateur nouveau = new Utilisateur(f.pseudo(), f.email(), age);
        utilisateurs.add(nouveau);
        return nouveau;
    }

    private boolean motDePasseRobuste(String mdp) {
        return mdp != null
                && mdp.length() >= 8
                && mdp.chars().anyMatch(Character::isUpperCase)
                && mdp.chars().anyMatch(Character::isDigit);
    }
}
