package fr.cours.bibliotheque;

/**
 * Résultat d'une requête d'agrégat (DTO).
 * JPQL peut remplir directement un record avec "SELECT new ...".
 */
public record StatistiqueAuteur(String auteur, Long nombreDeLivres, Double pagesEnMoyenne) {
}
