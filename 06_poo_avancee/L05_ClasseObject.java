import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/*
 * =============================================================================
 *  CHAPITRE 6.5 — LA CLASSE Object : toString(), equals(), hashCode()
 * =============================================================================
 *
 *  Toute classe hérite de java.lang.Object. Ses méthodes les plus importantes
 *  à redéfinir :
 *
 *    toString()  : représentation texte (utilisée par println et +)
 *                  par défaut : NomClasse@7a81197d  (illisible)
 *
 *    equals(o)   : égalité de CONTENU
 *                  par défaut : identique à ==  (même objet en mémoire)
 *
 *    hashCode()  : un entier utilisé par HashMap / HashSet
 *                  RÈGLE : si a.equals(b) alors a.hashCode() == b.hashCode()
 *                  -> si on redéfinit equals, on DOIT redéfinir hashCode !
 *
 *  Autres : getClass(), clone(), finalize() (obsolète)...
 *  (Les records génèrent automatiquement ces trois méthodes.)
 */

public class L05_ClasseObject {

    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // 1) Sans redéfinition
        // ---------------------------------------------------------------------
        PointBrut p1 = new PointBrut(1, 2);
        PointBrut p2 = new PointBrut(1, 2);
        System.out.println("toString par défaut : " + p1);         // PointBrut@xxxx
        System.out.println("p1.equals(p2) : " + p1.equals(p2));     // false ! (compare les adresses)

        // ---------------------------------------------------------------------
        // 2) Avec redéfinition
        // ---------------------------------------------------------------------
        Etudiant e1 = new Etudiant("E001", "Alice", 20);
        Etudiant e2 = new Etudiant("E001", "Alice Martin", 21);     // même numéro
        Etudiant e3 = new Etudiant("E002", "Bob", 22);

        System.out.println(e1);                                      // toString redéfini
        System.out.println("e1 == e2      : " + (e1 == e2));         // false : objets différents
        System.out.println("e1.equals(e2) : " + e1.equals(e2));      // true : même numéro étudiant
        System.out.println("e1.equals(e3) : " + e1.equals(e3));      // false
        System.out.println("hashCode égaux : " + (e1.hashCode() == e2.hashCode()));

        // ---------------------------------------------------------------------
        // 3) Pourquoi hashCode est indispensable : HashSet / HashMap
        // ---------------------------------------------------------------------
        Set<Etudiant> inscrits = new HashSet<>();
        inscrits.add(e1);
        inscrits.add(e2);       // considéré comme un doublon de e1 -> pas ajouté
        inscrits.add(e3);
        System.out.println("Nombre d'inscrits (sans doublon) : " + inscrits.size());   // 2

        Set<PointBrut> points = new HashSet<>();
        points.add(p1);
        points.add(p2);
        System.out.println("Points (sans equals/hashCode) : " + points.size());      // 2 : doublon non détecté

        // ---------------------------------------------------------------------
        // 4) getClass()
        // ---------------------------------------------------------------------
        Object o = e1;
        System.out.println("Classe réelle : " + o.getClass().getSimpleName());
    }
}

class PointBrut {
    int x, y;

    PointBrut(int x, int y) {
        this.x = x;
        this.y = y;
    }
    // aucune redéfinition
}

class Etudiant {
    private final String numero;        // identifiant unique
    private final String nom;
    private final int age;

    Etudiant(String numero, String nom, int age) {
        this.numero = numero;
        this.nom = nom;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Etudiant{numero=" + numero + ", nom=" + nom + ", age=" + age + "}";
    }

    /*
     * Recette d'un equals correct :
     *  1. même objet ? -> true
     *  2. null ou classe différente ? -> false
     *  3. cast, puis comparer les attributs significatifs
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Etudiant autre = (Etudiant) o;
        return numero.equals(autre.numero);     // deux étudiants sont égaux s'ils ont le même numéro
    }

    @Override
    public int hashCode() {
        return Objects.hash(numero);            // utiliser LES MÊMES attributs que dans equals
    }
}

/*
 * EXERCICE
 *  Créez une classe Produit (reference, nom, prix) où deux produits sont égaux
 *  s'ils ont la même référence. Redéfinissez toString, equals et hashCode, puis
 *  vérifiez qu'un HashSet n'accepte pas deux produits de même référence.
 */
