# Jeu du pendu en Java

Projet du TP « Utiliser GitHub pour gérer et suivre un projet informatique » (2A).

Auteur : Lou BORYS-GUILLEBAUD

## Contexte

Le pendu est un jeu où il faut deviner un mot caché en proposant des lettres une par une.
Chaque mauvaise lettre ajoute un morceau au dessin du pendu : au bout de 6 erreurs, la partie est perdue.

## Objectifs

- jouer au pendu dans la console de NetBeans ;
- choisir un niveau de difficulté ;
- suivre le développement du projet avec Git et GitHub.

## Fonctionnalités réalisées

- 3 niveaux de difficulté, avec une liste de mots pour chacun ;
- dessin du pendu en ASCII, qui avance à chaque erreur ;
- affichage du mot caché, des lettres déjà proposées et des essais restants ;
- saisies contrôlées : une seule lettre de A à Z, majuscule ou minuscule, accents acceptés (é devient E) ;
- message si une lettre a déjà été proposée (elle ne compte pas comme une erreur) ;
- score des victoires et des défaites, et possibilité de rejouer.

| Classe (`src/pendu/`) | Rôle |
|---|---|
| `Main` | menu, saisies du joueur, affichage et score |
| `Partie` | règles du jeu : lettres proposées, erreurs, victoire ou défaite |
| `Dessin` | les 7 étapes du dessin du pendu |
| `Dictionnaire` | les listes de mots et le tirage au hasard |

## Technologies utilisées

- Java (JDK 17 ou plus récent)
- NetBeans, projet Java avec Ant
- Git et GitHub

## Ouvrir et exécuter

1. Récupérer le projet : bouton **Code > Download ZIP**, ou `git clone` suivi de l'adresse du dépôt.
2. Dans NetBeans : **File > Open Project**, puis choisir le dossier du projet.
3. Clic droit sur le projet **JeuDuPendu > Run**.
4. Jouer dans la fenêtre **Output** : taper le niveau, puis une lettre à chaque tour, suivie d'Entrée.

Le fichier `nbproject/build-impl.xml` n'est pas dans le dépôt : NetBeans le crée à l'ouverture du projet.

## Exemple de partie

```
Mot : _ O L E I L
Lettres proposées : EALOIT   Essais restants : 4
Ta lettre : s
Bien joué, S est dans le mot !
GAGNÉ ! Le mot était SOLEIL (2 erreur(s)).
Score : 1 victoire(s), 0 défaite(s)
```
