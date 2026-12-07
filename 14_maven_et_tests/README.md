# Chapitre 14 — Maven et les tests unitaires (JUnit, AssertJ, Mockito)

Jusqu'ici, chaque leçon était un fichier seul lancé avec `java Fichier.java`.
Un **vrai projet** a des dizaines de classes, des **bibliothèques externes** et des **tests** :
pour ça on utilise un **outil de build**. Les deux standards sont **Maven** (utilisé ici) et **Gradle**.

## 1. Maven en 5 minutes

Maven lit le fichier `pom.xml` (*Project Object Model*), qui décrit :

| Élément du pom          | Rôle                                                            |
|-------------------------|-----------------------------------------------------------------|
| `groupId`               | l'organisation, en nom de domaine inversé : `fr.cours`          |
| `artifactId`            | le nom du projet : `banque`                                     |
| `version`               | `1.0.0-SNAPSHOT` (SNAPSHOT = en cours de développement)         |
| `<dependencies>`        | les bibliothèques à télécharger (depuis Maven Central)          |
| `<build><plugins>`      | les outils (compilateur, lanceur de tests...)                   |

### Structure standard d'un projet Maven (à respecter !)

```
14_maven_et_tests/
├── pom.xml
└── src/
    ├── main/java/fr/cours/banque/     <- le code de l'application
    └── test/java/fr/cours/banque/     <- les tests (même package)
```

### Commandes essentielles

```bash
mvn compile          # compile le code
mvn test             # compile + lance tous les tests
mvn package          # crée le .jar dans target/
mvn clean            # supprime le dossier target/
mvn clean verify     # tout reconstruire et tout vérifier (à faire avant un commit)
```

> Pas de Maven installé ? Les IDE (IntelliJ IDEA, VS Code + Extension Pack for Java, Eclipse)
> l'intègrent. Installer un JDK 25 : https://adoptium.net

## 2. Les tests unitaires

Un **test unitaire** vérifie automatiquement qu'une petite partie du code (une méthode,
une classe) fait ce qu'elle doit faire. Ils permettent de **modifier le code sans peur**.

Structure d'un bon test : **Given / When / Then** (ou *Arrange / Act / Assert*)

```java
@Test
void retirer_diminue_le_solde() {
    // GIVEN (étant donné) un compte avec 100 €
    Compte compte = new Compte("Alice", 100);
    // WHEN (quand) on retire 30 €
    compte.retirer(30);
    // THEN (alors) il reste 70 €
    assertThat(compte.getSolde()).isEqualTo(70);
}
```

| Outil       | Rôle                                                                  |
|-------------|-----------------------------------------------------------------------|
| **JUnit**   | le moteur de tests : `@Test`, `@BeforeEach`, `@ParameterizedTest`...  |
| **AssertJ** | des assertions lisibles : `assertThat(x).isEqualTo(y)`                |
| **Mockito** | des **faux objets** (mocks) pour isoler la classe testée              |

## 3. Le projet : une mini-banque testée

- `Compte` : la classe métier (dépôt, retrait, règles)
- `ServiceVirement` : virement entre comptes, qui **notifie** via une interface `Notificateur`
- `CompteTest` : tests simples, paramétrés, d'exceptions
- `ServiceVirementTest` : tests avec **Mockito** (on vérifie que la notification est envoyée
  sans envoyer de vrai email)

Lancer : `mvn test`

> Les numéros de version du `pom.xml` sont les plus récents au moment de l'écriture.
> Vérifiez les dernières sur https://central.sonatype.com
