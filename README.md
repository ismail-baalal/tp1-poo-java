# TP1 – Programmation Orientée Objet en Java

## Présentation

Ce travail pratique a pour objectif de mettre en pratique les principaux concepts de la programmation orientée objet en Java.

À travers six exercices, plusieurs notions sont abordées : l'héritage, la redéfinition des méthodes, les classes abstraites, les interfaces et le polymorphisme.

Chaque exercice permet d'appliquer ces notions à travers des exemples concrets.

## Technologies utilisées

- **Langage :** Java
- **JDK :** Java Development Kit
- **IDE :** IntelliJ IDEA

---

## Exercice 1 – Gestion d'une bibliothèque

**Objectif :** Créer une application permettant de représenter les personnes, les adhérents, les auteurs et les livres d'une bibliothèque.

**Notions utilisées :** Classes, objets, encapsulation, héritage et redéfinition de `toString()`.

**Fonctionnement :** La classe `Personne` regroupe les informations communes. Les classes `Adherent` et `Auteur` héritent de ses attributs. La classe `Livre` permet d'associer un ouvrage à son auteur et d'afficher ses informations.

**Résultat d'exécution :**

![Résultat de l'exercice 1](screenshots/exercice1.png)

---

## Exercice 2 – Gestion des véhicules

**Objectif :** Représenter différents types de véhicules en utilisant l'héritage.

**Notions utilisées :** Héritage, constructeurs et redéfinition des méthodes (`@Override`).

**Fonctionnement :** La classe `Vehicule` contient les informations communes. Les classes `Voiture`, `Moto` et `Avion` ajoutent leurs propres caractéristiques et redéfinissent la méthode `emettreSon()`.

**Résultat d'exécution :**

![Résultat de l'exercice 2](screenshots/exercice2.png)

---

## Exercice 3 – Gestion des employés

**Objectif :** Calculer les salaires des ingénieurs et des managers d'une entreprise informatique.

**Notions utilisées :** Classes abstraites, héritage et méthodes abstraites.

**Fonctionnement :** La classe abstraite `Employe` définit les informations communes et la méthode de calcul du salaire. Les classes `Ingenieur` et `Manager` appliquent chacune une augmentation spécifique de 15 % et 20 %.

**Résultat d'exécution :**

![Résultat de l'exercice 3](screenshots/exercice3.png)

---

## Exercice 4 – Figures géométriques

**Objectif :** Calculer l'aire et le périmètre de différentes figures géométriques.

**Notions utilisées :** Classes abstraites, héritage et redéfinition des méthodes.

**Fonctionnement :** La classe abstraite `Figure` définit les méthodes de calcul. Les classes concrètes, notamment `Cercle` et `Rectangle`, réalisent les calculs selon leurs dimensions et affichent leurs résultats.

**Résultat d'exécution :**

![Résultat de l'exercice 4](screenshots/exercice4.png)

---

## Exercice 5 – Gestion des emprunts avec les interfaces

**Objectif :** Mettre en place un système simple permettant de gérer l'emprunt et le retour de livres et de DVD.

**Notions utilisées :** Interfaces, implémentation (`implements`) et polymorphisme.

**Fonctionnement :** L'interface `Empruntable` définit les méthodes d'emprunt et de retour. Les classes `Livre` et `DVD` les implémentent. La classe `Utilisateur` permet de manipuler les différents objets empruntables.

**Résultat d'exécution :**

![Résultat de l'exercice 5](screenshots/exercice5.png)

---

## Exercice 6 – Gestion des paiements

**Objectif :** Simuler différents moyens de paiement dans une application de gestion des commandes.

**Notions utilisées :** Classes abstraites, héritage, redéfinition des méthodes et polymorphisme.

**Fonctionnement :** La classe abstraite `Paiement` définit une méthode commune. Les classes `CarteCredit` et `PayPal` proposent chacune leur propre traitement du paiement. La classe `Commande` utilise le polymorphisme pour effectuer le paiement sans dépendre directement de son type.

**Résultat d'exécution :**

![Résultat de l'exercice 6](screenshots/exercice6.png)

---

## Organisation du projet

```text
tp1-poo-java/
│
├── README.md
├── screenshots/
│   ├── exercice1.png
│   ├── exercice2.png
│   ├── exercice3.png
│   ├── exercice4.png
│   ├── exercice5.png
│   └── exercice6.png
│
└── src/main/java/
    ├── ex1/
    ├── ex2/
    ├── ex3/
    ├── ex4/
    ├── ex5/
    └── ex6/
```

## Conclusion

Ce TP m'a permis de mieux comprendre et d'appliquer les principaux concepts de la programmation orientée objet en Java. Les six exercices m'ont donné l'occasion de travailler sur différentes structures de classes et de découvrir leur utilisation dans des situations concrètes.