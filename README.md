# ☕ Apprendre Java de A à Z — de Java natif à la POO et aux frameworks

Cours complet **en français**, orienté **code propre** et **programmation orientée objet**,
basé sur **Java 25 (LTS)**.

- Chaque notion est dans **son propre fichier** (`Lxx_...java`) : explication en commentaire en haut,
  exemples commentés dans le code, exercices à la fin.
- Chaque chapitre se termine par un **projet** (`Projet_...java`) qui réutilise les notions vues.
- Les chapitres 14 et 15 sont de **vrais projets Maven** (structure professionnelle).

## 🛠️ Installation

1. Installer un **JDK 25** : https://adoptium.net (Temurin 25 LTS) — vérifier avec `java -version`
2. Un éditeur : **IntelliJ IDEA** (Community, gratuit) ou **VS Code** + « Extension Pack for Java »
3. Pour les chapitres 14 et 15 : **Maven** (`mvn -v`), souvent déjà intégré à l'IDE

### Lancer une leçon (chapitres 1 à 13)

```bash
cd 01_les_bases
java L01_HelloWorld.java          # compile en mémoire et exécute, pas besoin de javac
```

## 📚 Programme

### Partie 1 — Les fondamentaux (Java « natif »)

| Chapitre | Contenu | Projet |
|----------|---------|--------|
| [01 — Les bases](01_les_bases) | Hello World et JVM, variables et types, opérateurs, entrées/sorties (`Scanner`), conversions, chaînes de caractères | Calculatrice |
| [02 — Conditions et boucles](02_conditions_et_boucles) | `if/else`, `switch` (moderne), `for`, `while`, `do-while`, `break/continue` | Jeu de devinette |
| [03 — Tableaux](03_tableaux) | Tableaux 1D et 2D, classe `Arrays`, algorithmes de tri et de recherche | Gestion de notes |
| [04 — Méthodes](04_methodes) | Définir une méthode, passage par valeur, surcharge, varargs, portée, récursivité | Convertisseur |

### Partie 2 — La programmation orientée objet (POO)

| Chapitre | Contenu | Projet |
|----------|---------|--------|
| [05 — POO : les bases](05_poo_les_bases) | Classes et objets, constructeurs et `this`, **encapsulation**, `static`, packages et modificateurs d'accès, `final` et **records** | Compte bancaire |
| [06 — POO avancée](06_poo_avancee) | **Héritage**, **polymorphisme**, classes abstraites, **interfaces**, classe `Object` (`equals`/`hashCode`/`toString`), classes internes et anonymes, **enums**, classes **scellées** | Gestion des employés et paie |
| [07 — Exceptions](07_exceptions) | `try/catch/finally`, `throw/throws`, exceptions personnalisées, `try-with-resources` | Validateur d'inscription |
| [08 — Génériques et collections](08_generiques_et_collections) | Génériques, `List`, `Set`, `Map`, files et piles, `Comparable`/`Comparator` | Bibliothèque |

### Partie 3 — Java moderne

| Chapitre | Contenu | Projet |
|----------|---------|--------|
| [09 — Programmation fonctionnelle](09_programmation_fonctionnelle) | **Lambdas**, interfaces fonctionnelles, références de méthodes, **Streams**, `Collectors`, **Gatherers** (Java 24), `Optional` | Tableau de bord des ventes |
| [10 — Java moderne (10 → 25)](10_java_moderne) | `var`, text blocks, **pattern matching** (`switch`, record patterns, `_`), records avancés, collections séquencées, **Java 25** : fichiers compacts, `main` d'instance, constructeurs flexibles, `import module` ; dates `java.time` | Gestionnaire de tâches |
| [11 — Fichiers et I/O](11_fichiers_et_io) | `Path` et `Files` (NIO.2), dossiers, CSV, `.properties` | Carnet de contacts persistant |
| [12 — Concurrence](12_concurrence) | Threads, `synchronized`/`Atomic`/`Lock`, `ExecutorService`, `CompletableFuture`, **threads virtuels** (Java 21) | Comparateur de prix multi-boutiques |
| [13 — Conception objet](13_conception_objet_solid_patterns) | Principes **SOLID**, design patterns : Singleton, Factory, Builder, Adapter, Decorator, Facade, Strategy, Observer, Template Method | Cœur d'une boutique en ligne |

### Partie 4 — Le monde professionnel

| Chapitre | Contenu |
|----------|---------|
| [14 — Maven et tests](14_maven_et_tests) | Structure d'un projet Maven, `pom.xml`, tests unitaires **JUnit**, **AssertJ**, **Mockito** |
| [15 — Frameworks](15_frameworks) | Vue d'ensemble et comparaison des frameworks ↓ |

| Framework | Catégorie | Ce qu'il fait de mieux | Projet |
|-----------|-----------|------------------------|--------|
| [Spring Boot](15_frameworks/01_spring_boot) | Web & microservices | Le standard en entreprise pour les API REST et microservices | API REST Todo + JPA + validation + tests |
| [Hibernate (JPA)](15_frameworks/02_hibernate_jpa) | Base de données (ORM) | Manipuler une base relationnelle avec des objets Java | Bibliothèque Auteurs/Livres, JPQL |
| [Quarkus](15_frameworks/03_quarkus) | Cloud-native | Démarrage ultra-rapide, faible mémoire, compilation native | API Todo avec Panache |
| [Micronaut](15_frameworks/04_micronaut) | Cloud & serverless | Injection à la compilation, idéal pour le serverless | API Todo + client HTTP déclaratif |
| [Jakarta EE](15_frameworks/05_jakarta_ee) | Entreprise | Les standards officiels (ex-Java EE) | API Todo en JAX-RS + CDI |
| [JavaFX](15_frameworks/06_javafx) | Interface de bureau | Applications de bureau | Todo de bureau en MVC |
| [Vaadin](15_frameworks/07_vaadin) | Interface web en Java | Interfaces web sans JavaScript | Todo web avec `Grid` et `Binder` |

## ✅ Les règles de code propre suivies dans ce cours

1. **Nommage clair** : `calculerSalaire()` plutôt que `calc()` ; classes en `PascalCase`,
   méthodes/variables en `camelCase`, constantes en `MAJUSCULES_AVEC_UNDERSCORES`.
2. **Encapsulation** : attributs `private`, `final` dès que possible, pas de setters inutiles.
3. **Une responsabilité par classe et par méthode** ; des méthodes courtes.
4. **Programmer pour des interfaces** (`List<String> x = new ArrayList<>()`), injecter les dépendances.
5. **Immuabilité** par défaut (records, `List.of`, `List.copyOf`).
6. **Valider tôt** (« fail fast ») et lever des exceptions explicites.
7. **Pas de `null` en retour** : `Optional` ou collection vide.
8. **Tester** son code (chapitre 14).

## 🗺️ Et après ?

Spring Security, Spring Data avec PostgreSQL, Docker, Kubernetes, CI/CD (GitHub Actions),
Kafka, architecture hexagonale, Kotlin... Bon apprentissage !
