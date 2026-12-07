import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/*
 * =============================================================================
 *  PROJET CHAPITRE 5 — GESTION DE COMPTES BANCAIRES
 * =============================================================================
 *
 *  Notions utilisées :
 *    - classes et objets, constructeurs, this
 *    - ENCAPSULATION : attributs private, getters, méthodes de contrôle
 *    - static : numéro de compte auto-incrémenté
 *    - record : une Operation immuable
 *    - final, tableaux/listes d'objets, Scanner, switch
 *
 *  Classes :
 *    Operation       (record)  : une opération (type, montant, date)
 *    Compte                    : un compte encapsulé
 *    Banque                    : contient plusieurs comptes
 *    Projet_CompteBancaire     : le menu (main)
 */

public class Projet_CompteBancaire {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Banque banque = new Banque("Banque Java");

        // Quelques comptes de départ
        banque.ouvrirCompte("Alice", 500);
        banque.ouvrirCompte("Bob", 120);

        int choix;
        do {
            System.out.println();
            System.out.println("===== " + banque.getNom() + " =====");
            System.out.println("1. Lister les comptes");
            System.out.println("2. Ouvrir un compte");
            System.out.println("3. Déposer");
            System.out.println("4. Retirer");
            System.out.println("5. Virement");
            System.out.println("6. Relevé d'un compte");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");
            choix = sc.nextInt();

            try {
                switch (choix) {
                    case 1 -> banque.afficherComptes();
                    case 2 -> {
                        System.out.print("Titulaire : ");
                        String nom = sc.next();
                        System.out.print("Dépôt initial : ");
                        Compte c = banque.ouvrirCompte(nom, sc.nextDouble());
                        System.out.println("Compte n°" + c.getNumero() + " créé.");
                    }
                    case 3 -> {
                        Compte c = demanderCompte(sc, banque);
                        System.out.print("Montant : ");
                        c.deposer(sc.nextDouble());
                        System.out.println("Nouveau solde : " + c.getSolde() + " €");
                    }
                    case 4 -> {
                        Compte c = demanderCompte(sc, banque);
                        System.out.print("Montant : ");
                        c.retirer(sc.nextDouble());
                        System.out.println("Nouveau solde : " + c.getSolde() + " €");
                    }
                    case 5 -> {
                        System.out.print("Compte source -> ");
                        Compte source = demanderCompte(sc, banque);
                        System.out.print("Compte destination -> ");
                        Compte dest = demanderCompte(sc, banque);
                        System.out.print("Montant : ");
                        source.virer(sc.nextDouble(), dest);
                        System.out.println("Virement effectué.");
                    }
                    case 6 -> demanderCompte(sc, banque).afficherReleve();
                    case 0 -> System.out.println("Au revoir !");
                    default -> System.out.println("Choix invalide.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Opération refusée : " + e.getMessage());
            }
        } while (choix != 0);

        sc.close();
    }

    static Compte demanderCompte(Scanner sc, Banque banque) {
        System.out.print("Numéro de compte : ");
        return banque.trouver(sc.nextInt());
    }
}

/** Une opération est immuable : un record est parfait. */
record Operation(String type, double montant, LocalDateTime date) {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    @Override
    public String toString() {
        return String.format("%s  %-10s %10.2f €", date.format(FORMAT), type, montant);
    }
}

class Compte {
    private static int prochainNumero = 1001;      // partagé par tous les comptes

    private final int numero;
    private final String titulaire;
    private double solde;
    private final List<Operation> operations = new ArrayList<>();

    Compte(String titulaire, double depotInitial) {
        if (titulaire == null || titulaire.isBlank()) {
            throw new IllegalArgumentException("Titulaire obligatoire");
        }
        this.numero = prochainNumero++;
        this.titulaire = titulaire;
        if (depotInitial > 0) {
            deposer(depotInitial);
        }
    }

    int getNumero() { return numero; }
    String getTitulaire() { return titulaire; }
    double getSolde() { return solde; }

    void deposer(double montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("Le montant doit être positif");
        }
        solde += montant;
        operations.add(new Operation("Dépôt", montant, LocalDateTime.now()));
    }

    void retirer(double montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("Le montant doit être positif");
        }
        if (montant > solde) {
            throw new IllegalStateException("Solde insuffisant (" + solde + " €)");
        }
        solde -= montant;
        operations.add(new Operation("Retrait", -montant, LocalDateTime.now()));
    }

    void virer(double montant, Compte destination) {
        if (destination == this) {
            throw new IllegalArgumentException("Virement vers le même compte impossible");
        }
        retirer(montant);
        destination.deposer(montant);
    }

    void afficherReleve() {
        System.out.println("--- Relevé du compte " + numero + " (" + titulaire + ") ---");
        for (Operation op : operations) {
            System.out.println("  " + op);
        }
        System.out.printf("  SOLDE : %.2f €%n", solde);
    }

    @Override
    public String toString() {
        return String.format("[%d] %-10s %10.2f €", numero, titulaire, solde);
    }
}

class Banque {
    private final String nom;
    private final List<Compte> comptes = new ArrayList<>();

    Banque(String nom) {
        this.nom = nom;
    }

    String getNom() { return nom; }

    Compte ouvrirCompte(String titulaire, double depotInitial) {
        Compte c = new Compte(titulaire, depotInitial);
        comptes.add(c);
        return c;
    }

    Compte trouver(int numero) {
        for (Compte c : comptes) {
            if (c.getNumero() == numero) {
                return c;
            }
        }
        throw new IllegalArgumentException("Compte " + numero + " introuvable");
    }

    void afficherComptes() {
        double total = 0;
        for (Compte c : comptes) {
            System.out.println(c);
            total += c.getSolde();
        }
        System.out.printf("Total des dépôts : %.2f €%n", total);
    }
}
