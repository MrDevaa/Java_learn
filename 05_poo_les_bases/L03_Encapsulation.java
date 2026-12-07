import java.util.ArrayList;
import java.util.List;

/*
 * =============================================================================
 *  CHAPITRE 5.3 — L'ENCAPSULATION : private, getters et setters
 * =============================================================================
 *
 *  ENCAPSULATION = cacher les données internes d'un objet et n'y donner
 *  accès qu'à travers des méthodes contrôlées. Objectifs :
 *    - empêcher de mettre l'objet dans un état invalide (solde négatif...)
 *    - pouvoir changer l'implémentation interne sans casser le code qui l'utilise
 *
 *  Règle d'or : attributs PRIVATE, méthodes PUBLIC.
 *
 *      private double solde;                       // inaccessible de l'extérieur
 *      public double getSolde() { return solde; }  // GETTER : lecture
 *      public void setX(...) { ...validation... }  // SETTER : écriture contrôlée
 *
 *  Convention de nommage : getNom(), setNom(...), isActif() pour un boolean.
 */

public class L03_Encapsulation {

    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // 1) Sans encapsulation : n'importe qui peut casser l'objet
        // ---------------------------------------------------------------------
        CompteFragile fragile = new CompteFragile();
        fragile.solde = -1_000_000;          // rien ne l'empêche !
        System.out.println("Compte fragile : " + fragile.solde);

        // ---------------------------------------------------------------------
        // 2) Avec encapsulation
        // ---------------------------------------------------------------------
        CompteBancaire compte = new CompteBancaire("Alice", 100);
        // compte.solde = 1_000_000;        // ERREUR DE COMPILATION : solde est private
        compte.deposer(50);
        compte.retirer(30);
        System.out.println("Solde de " + compte.getTitulaire() + " : " + compte.getSolde() + " €");

        try {
            compte.retirer(10_000);
        } catch (IllegalStateException e) {
            System.out.println("Refusé : " + e.getMessage());
        }
        try {
            compte.deposer(-20);
        } catch (IllegalArgumentException e) {
            System.out.println("Refusé : " + e.getMessage());
        }

        // L'historique renvoyé est une copie non modifiable : l'extérieur ne peut pas le changer
        System.out.println("Historique : " + compte.getHistorique());
        try {
            compte.getHistorique().add("fraude");
        } catch (UnsupportedOperationException e) {
            System.out.println("Impossible de modifier l'historique de l'extérieur");
        }

        // ---------------------------------------------------------------------
        // 3) Getters / setters avec validation
        // ---------------------------------------------------------------------
        Utilisateur u = new Utilisateur("bob", "bob@mail.com", 25);
        u.setAge(26);
        System.out.println(u.getPseudo() + " a " + u.getAge() + " ans, email : " + u.getEmail());
        try {
            u.setEmail("pas-un-email");
        } catch (IllegalArgumentException e) {
            System.out.println("Refusé : " + e.getMessage());
        }
        u.setActif(false);
        System.out.println("Actif ? " + u.isActif());

        // ---------------------------------------------------------------------
        // 4) Attribut "calculé" : pas stocké, calculé par le getter
        // ---------------------------------------------------------------------
        Temperature t = new Temperature(25);
        System.out.println(t.getCelsius() + " °C = " + t.getFahrenheit() + " °F");
        t.setCelsius(100);
        System.out.println(t.getCelsius() + " °C = " + t.getFahrenheit() + " °F");
    }
}

class CompteFragile {
    double solde;            // accessible par tout le monde
}

class CompteBancaire {
    private final String titulaire;          // final : ne change jamais après le constructeur
    private double solde;
    private final List<String> historique = new ArrayList<>();

    public CompteBancaire(String titulaire, double soldeInitial) {
        this.titulaire = titulaire;
        if (soldeInitial > 0) {
            deposer(soldeInitial);
        }
    }

    // Getters : lecture seule (pas de setSolde : on passe par deposer/retirer)
    public String getTitulaire() { return titulaire; }
    public double getSolde() { return solde; }

    public List<String> getHistorique() {
        return List.copyOf(historique);      // copie non modifiable : protège l'original
    }

    public void deposer(double montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("Le dépôt doit être positif");
        }
        solde += montant;
        historique.add("+" + montant);
    }

    public void retirer(double montant) {
        if (montant > solde) {
            throw new IllegalStateException("Solde insuffisant (" + solde + " €)");
        }
        solde -= montant;
        historique.add("-" + montant);
    }
}

class Utilisateur {
    private String pseudo;
    private String email;
    private int age;
    private boolean actif = true;

    public Utilisateur(String pseudo, String email, int age) {
        this.pseudo = pseudo;
        setEmail(email);          // on réutilise la validation des setters
        setAge(age);
    }

    public String getPseudo() { return pseudo; }

    public String getEmail() { return email; }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Email invalide : " + email);
        }
        this.email = email;
    }

    public int getAge() { return age; }

    public void setAge(int age) {
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("Âge invalide : " + age);
        }
        this.age = age;
    }

    public boolean isActif() { return actif; }          // "is" pour un boolean

    public void setActif(boolean actif) { this.actif = actif; }
}

class Temperature {
    private double celsius;

    public Temperature(double celsius) {
        setCelsius(celsius);
    }

    public double getCelsius() { return celsius; }

    public void setCelsius(double celsius) {
        if (celsius < -273.15) {
            throw new IllegalArgumentException("En dessous du zéro absolu !");
        }
        this.celsius = celsius;
    }

    public double getFahrenheit() {           // aucun attribut "fahrenheit" : valeur calculée
        return celsius * 9 / 5 + 32;
    }
}

/*
 * EXERCICE
 *  Créez une classe Produit encapsulée (nom, prix, stock) :
 *   - le prix ne peut pas être négatif
 *   - le stock ne se modifie que par ajouterStock(n) et vendre(n)
 *   - vendre(n) refuse si le stock est insuffisant
 */
