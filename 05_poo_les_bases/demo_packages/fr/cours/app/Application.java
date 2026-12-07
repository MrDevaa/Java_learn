package fr.cours.app;

import fr.cours.modele.Article;
import fr.cours.outils.Calculatrice;

/**
 * Point d'entrée de la démo. Voir L05_PackagesEtModificateursAcces.java
 * pour les commandes de compilation et d'exécution.
 */
public class Application {

    public static void main(String[] args) {
        Article clavier = new Article("Clavier", 50.0, 12);
        System.out.println(clavier);
        System.out.println("Prix soldé (-20 %) : " + clavier.prixSolde(20) + " €");
        System.out.println("Total : " + Calculatrice.additionner(clavier.getPrix(), 19.9) + " €");

        // clavier.stock = 0;            // ERREUR : protected, et Application n'est ni dans
        //                                  le package fr.cours.modele ni une sous-classe
    }
}
