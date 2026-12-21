# Exercice Généricité en Java

## Description

Ce projet est réalisé dans le cadre d'un exercice pratique en Java. Il a pour objectif de mettre en application la programmation générique (Generics), les interfaces et les principes de la programmation orientée objet (POO).

Le projet consiste à créer un système de gestion générique permettant de manipuler des produits, des clients et des commandes.

## Structure du projet

Le projet contient les classes et interfaces suivantes :

- **Entite.java** : classe mère contenant l'identifiant (`id`).
- **Produit.java** : classe représentant un produit avec son nom et son prix.
- **Client.java** : classe représentant un client avec son nom et son email.
- **Commande.java** : classe représentant une commande avec son montant.
- **Repository.java** : interface générique définissant les opérations de gestion des entités.
- **RepositoryMemoire.java** : classe générique qui implémente l'interface Repository et stocke les éléments dans une ArrayList.
- **AffichageUtils.java** : classe utilitaire contenant une méthode générique pour afficher une liste d'éléments.
- **AppRepository.java** : classe principale permettant de tester les fonctionnalités du projet.

## Fonctionnalités

Le projet permet de :

- Ajouter des produits, des clients et des commandes.
- Rechercher un élément à partir de son identifiant.
- Supprimer un élément à partir de son identifiant.
- Afficher la liste des éléments.
- Utiliser une interface générique pour gérer différents types d'entités.

## Concepts Java utilisés

- Programmation orientée objet (POO).
- Héritage.
- Interfaces.
- Généricité (Generics).
- Classes et méthodes génériques.
- ArrayList.
- Boucle `for-each`.
- Redéfinition de la méthode `toString()`.

## Exécution du projet

1. Ouvrir le projet dans IntelliJ IDEA.
2. Accéder à la classe `AppRepository`.
3. Exécuter la méthode `main()`.

## Technologies utilisées

- Java
- IntelliJ IDEA
- Git et GitHub

## Auteur

**Ayoub Jaidi**
