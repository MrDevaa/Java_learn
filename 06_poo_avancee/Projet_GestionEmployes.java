import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/*
 * =============================================================================
 *  PROJET CHAPITRE 6 — GESTION DES EMPLOYÉS ET DE LA PAIE
 * =============================================================================
 *
 *  Notions utilisées :
 *    - HÉRITAGE        : Collaborateur -> Salarie, Freelance, Responsable
 *    - CLASSE ABSTRAITE: Collaborateur définit calculerSalaire() sans l'implémenter
 *    - POLYMORPHISME   : une List<Collaborateur> contenant des types différents
 *    - INTERFACES      : Payable, Evaluable (contrats de comportement)
 *    - ENUM            : Departement avec attribut
 *    - equals/hashCode/toString (classe Object)
 *    - super(...)      : appel du constructeur parent
 *
 *  Lancer :  java Projet_GestionEmployes.java
 */

public class Projet_GestionEmployes {

    public static void main(String[] args) {
        Entreprise entreprise = new Entreprise("JavaCorp");

        Responsable alice = new Responsable("Alice", Departement.INFORMATIQUE, 4_200, 800);
        Salarie bob = new Salarie("Bob", Departement.INFORMATIQUE, 2_900);
        Salarie chloe = new Salarie("Chloé", Departement.MARKETING, 2_600);
        Freelance david = new Freelance("David", Departement.MARKETING, 450, 12);

        alice.ajouterMembre(bob);
        alice.ajouterMembre(chloe);

        entreprise.embaucher(alice);
        entreprise.embaucher(bob);
        entreprise.embaucher(chloe);
        entreprise.embaucher(david);

        entreprise.afficherFichesDePaie();
        System.out.printf("%nMasse salariale totale : %.2f €%n", entreprise.masseSalariale());

        System.out.println("\n--- Évaluations ---");
        entreprise.evaluerTous();

        System.out.println("\n--- Par département ---");
        for (Departement d : Departement.values()) {
            System.out.printf("%-14s : %.2f €%n", d.getLibelle(), entreprise.masseSalariale(d));
        }
    }
}

// =============================================================================
//  ENUM
// =============================================================================
enum Departement {
    INFORMATIQUE("Informatique"),
    MARKETING("Marketing"),
    RH("Ressources humaines");

    private final String libelle;

    Departement(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }
}

// =============================================================================
//  INTERFACES : des "capacités"
// =============================================================================
interface Payable {
    double calculerSalaire();
}

interface Evaluable {
    String evaluer();
}

// =============================================================================
//  CLASSE ABSTRAITE : ce que tous les employés ont en commun
// =============================================================================
abstract class Collaborateur implements Payable {

    private static int compteurMatricule = 1000;

    private final int matricule;
    private final String nom;
    private final Departement departement;

    protected Collaborateur(String nom, Departement departement) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom est obligatoire");
        }
        this.matricule = ++compteurMatricule;
        this.nom = nom;
        this.departement = departement;
    }

    /** Chaque type d'employé est payé différemment : méthode abstraite. */
    @Override
    public abstract double calculerSalaire();

    /** Méthode "template" : la même pour tous, mais qui utilise le polymorphisme. */
    public String ficheDePaie() {
        return String.format("#%d %-8s %-12s %-14s %10.2f €",
                matricule, nom, getClass().getSimpleName(), departement.getLibelle(), calculerSalaire());
    }

    public int getMatricule()            { return matricule; }
    public String getNom()               { return nom; }
    public Departement getDepartement()  { return departement; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Collaborateur autre)) return false;
        return matricule == autre.matricule;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(matricule);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[" + matricule + ", " + nom + "]";
    }
}

// =============================================================================
//  SOUS-CLASSES
// =============================================================================
class Salarie extends Collaborateur implements Evaluable {

    private final double salaireMensuel;

    public Salarie(String nom, Departement departement, double salaireMensuel) {
        super(nom, departement);
        this.salaireMensuel = salaireMensuel;
    }

    @Override
    public double calculerSalaire() {
        return salaireMensuel;
    }

    @Override
    public String evaluer() {
        return getNom() + " : objectifs atteints";
    }
}

class Responsable extends Salarie {

    private final double prime;
    private final List<Collaborateur> equipe = new ArrayList<>();

    public Responsable(String nom, Departement departement, double salaireMensuel, double prime) {
        super(nom, departement, salaireMensuel);
        this.prime = prime;
    }

    public void ajouterMembre(Collaborateur e) {
        equipe.add(e);
    }

    /** On réutilise le calcul du parent avec super, puis on ajoute la prime. */
    @Override
    public double calculerSalaire() {
        return super.calculerSalaire() + prime + 50 * equipe.size();
    }

    @Override
    public String evaluer() {
        return getNom() + " : manage une équipe de " + equipe.size() + " personne(s)";
    }
}

class Freelance extends Collaborateur {

    private final double tarifJournalier;
    private final int joursTravailles;

    public Freelance(String nom, Departement departement, double tarifJournalier, int joursTravailles) {
        super(nom, departement);
        this.tarifJournalier = tarifJournalier;
        this.joursTravailles = joursTravailles;
    }

    @Override
    public double calculerSalaire() {
        return tarifJournalier * joursTravailles;
    }
}

// =============================================================================
//  L'ENTREPRISE : manipule des Collaborateur sans connaître leur type exact
// =============================================================================
class Entreprise {

    private final String nom;
    private final List<Collaborateur> employes = new ArrayList<>();

    public Entreprise(String nom) {
        this.nom = nom;
    }

    public void embaucher(Collaborateur e) {
        if (employes.contains(e)) {        // utilise equals()
            throw new IllegalStateException(e + " est déjà embauché");
        }
        employes.add(e);
    }

    public void afficherFichesDePaie() {
        System.out.println("===== Fiches de paie " + nom + " =====");
        employes.stream()
                .sorted(Comparator.comparingDouble(Collaborateur::calculerSalaire).reversed())
                .forEach(e -> System.out.println(e.ficheDePaie()));
    }

    public double masseSalariale() {
        double total = 0;
        for (Payable p : employes) {          // polymorphisme via l'interface
            total += p.calculerSalaire();
        }
        return total;
    }

    public double masseSalariale(Departement d) {   // surcharge
        double total = 0;
        for (Collaborateur e : employes) {
            if (e.getDepartement() == d) {
                total += e.calculerSalaire();
            }
        }
        return total;
    }

    public void evaluerTous() {
        for (Collaborateur e : employes) {
            if (e instanceof Evaluable ev) {          // pattern matching instanceof
                System.out.println(ev.evaluer());
            } else {
                System.out.println(e.getNom() + " : pas d'évaluation (prestataire)");
            }
        }
    }
}

/*
 * POUR ALLER PLUS LOIN
 *  1. Ajoutez un type Stagiaire (gratification fixe de 600 €).
 *  2. Ajoutez une interface Promouvable avec une méthode promouvoir().
 *  3. Transformez Collaborateur en "sealed abstract class" et utilisez un switch
 *     exhaustif pour calculer les congés selon le type.
 */
