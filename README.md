Projet Puissance 4 - Java

Auteur : Henri Turcas Cours :  Java

📝 Description du projet

Ce projet est une implémentation du jeu Puissance 4 en Java, jouable dans la console. Il permet d'affronter une Intelligence Artificielle (IA) ou de jouer à deux joueurs humains.

L'objectif principal a été de concevoir une application robuste, maintenable et lisible, en respectant les principes de la Programmation Orientée Objet (POO).
🔄 Note sur la démarche et l'évolution du code

Lors de la phase initiale de développement, j'avais exploré des pistes algorithmiques complexes (notamment pour la gestion de l'historique et de l'IA). Cependant, après analyse, j'ai réalisé que cette complexité nuisait à la lisibilité et à la stabilité du projet.

J'ai donc pris la décision de refondre le projet (Refactoring) pour revenir à une architecture plus saine et maîtrisée :

    Architecture MVC : Séparation claire entre les données (Board), l'affichage (ConsoleView) et la logique de jeu (Game).

    Algorithmes explicites : J'ai remplacé les simulations complexes par des logiques itératives claires (boucles).

    Structures de données simples : Utilisation de ArrayList pour gérer l'historique plutôt que des piles (Stack) complexes.

Cette version finale privilégie la clarté du code et le respect des consignes académiques.

🚀 Fonctionnalités implémentées

Le projet couvre les fonctionnalités de base ainsi que plusieurs bonus du barème :
1. Jeu complet et Règles

    Détection de victoire (Verticale, Horizontale, Diagonales).

    Gestion du match nul (grille pleine).

    Vérification des entrées utilisateur (robustesse contre les erreurs de saisie).

2. Intelligence Artificielle (IA) [Bonus]

Une IA "intelligente mais accessible" a été implémentée avec une stratégie en 3 étapes :

    Attaque : Elle vérifie si elle peut gagner immédiatement au prochain coup.

    Défense : Si elle ne peut pas gagner, elle vérifie si le joueur va gagner et tente de le bloquer.

    Hasard : Sinon, elle joue dans une colonne valide aléatoire.

3. Fonctionnalité "Retour en arrière" (Undo) [Bonus]

    Le joueur peut annuler son dernier coup en tapant -1.

    Gestion spécifique contre l'IA : L'annulation gère intelligemment le tour par tour. Annuler contre l'IA revient deux coups en arrière (le coup de l'IA + le coup du joueur) pour redonner réellement la main à l'humain.

4. Statistiques de jeu [Bonus]

    Un module de statistiques (Stats.java) suit le nombre de victoires du Joueur 1, du Joueur 2 (ou IA) et les matchs nuls sur toute la session.

5. Interface Graphique Console [Bonus]

    Utilisation des codes couleurs pour différencier les joueurs (Rouge/Jaune) et rendre la grille lisible.

6. Temps de réflexion de l'IA (1000ms) [Bonus]

    Mise en place d'un temps de réflexion de l'IA avant quelle ne pose son jeton pour éviter de frustrer l'humain. Temps mis : 1000 ms (1 seconde).

🛠 Choix Techniques

    Architecture : Le projet suit une logique modulaire.

        Board : Ne gère que la grille et la vérification des règles.

        ConsoleView : Ne gère que les System.out.println.

        App : Point d'entrée.

    Polymorphisme : Utilisation de l'interface Player permettant d'interchanger facilement HumanPlayer et AIPlayer sans modifier le moteur de jeu.

    Gestion d'erreurs : Utilisation de Scanner sécurisé pour éviter les crashs si l'utilisateur entre du texte au lieu d'un nombre.

▶️ Comment lancer le jeu


En entrant la commande :
Bash

java App.java


    Ou Compiler les fichiers :
    Bash

javac *.java

Lancer l'application :
Bash

java App

Suivre les instructions à l'écran.

