
# UBGarden - Jeu de jardinage

## Description
UBGarden est un jeu où vous incarnez un jardinier qui doit collecter des carottes, éviter les insectes nuisibles et retrouver un hérisson perdu dans le jardin.

## Objectif du jeu
- Collecter toutes les carottes du niveau
- Trouver le hérisson caché dans le jardin
- Survivre aux attaques des guêpes et frelons
- Passer tous les niveaux

## Commandes
| Touche | Action |
|--------|--------|
| ↑ (Flèche haut) | Se déplacer vers le haut |
| ↓ (Flèche bas) | Se déplacer vers le bas |
| ← (Flèche gauche) | Se déplacer vers la gauche |
| → (Flèche droite) | Se déplacer vers la droite |
| E | Utiliser une bombe insecticide |
| ESC | Quitter le jeu |

## Éléments du jeu

### Décors
| Symbole | Élément | Description |
|---------|---------|-------------|
| G | Herbe (Grass) | Terrain de base, coût 1 énergie |
| L | Terre (Land) | Terrain difficile, coût 2 énergie |
| T | Arbre (Tree) | Obstacle infranchissable |
| F | Fleurs (Flowers) | Décoration |

### Bonus à collecter
| Symbole | Élément | Effet |
|---------|---------|-------|
| C | Carottes | À collecter pour ouvrir les portes |
| A | Pomme | Restaure l'énergie +20 et guérit la maladie |
| P | Pomme empoisonnée | Rend malade (déplacement plus coûteux) |
| B | Bombe insecticide | Augmente le nombre de bombes disponibles |

### Portes
| Symbole | Élément | Description |
|---------|---------|-------------|
| D | Porte fermée | Infranchissable, s'ouvre quand toutes les carottes sont collectées |
| O | Porte ouverte | Permet de passer au niveau suivant |

### Insectes
| Symbole | Élément | Dégâts | Vies | Comportement |
|---------|---------|--------|------|--------------|
| n | Guêpe (Wasp) | 5 dégâts | 1 vie | Se déplace vers le jardinier |
| N | Frelon (Hornet) | 15 dégâts | 2 vies | Se déplace vers le jardinier |

### Autres
| Symbole | Élément | Description |
|---------|---------|-------------|
| H | Hérisson (Hedgehog) | Objectif à trouver pour gagner |
| x | Jardinier (Gardener) | Votre personnage |

## Système de jeu

### Énergie
- Le jardinier commence avec **100 points d'énergie**
- Marcher sur l'herbe : **-1 énergie**
- Marcher sur la terre : **-2 énergie**
- Rester immobile : **récupération d'énergie progressive**
- Attrapé par une guêpe : **-5 énergie**
- Attrapé par un frelon : **-15 énergie**

### Maladie
- Manger une pomme empoisonnée rend malade (durée: 5 secondes)
- En état de maladie, le coût des déplacements est doublé
- Manger une pomme normale guérit la maladie

### Bombes insecticides
- Le jardinier commence avec **3 bombes**
- Appuyez sur **E** pour utiliser une bombe
- La bombe tue tous les insectes dans la case du jardinier et les cases adjacentes
- Les guêpes meurent en 1 coup, les frelons en 2 coups

### Carottes
- Collectez toutes les carottes du niveau
- Les portes s'ouvrent automatiquement quand toutes les carottes sont collectées

### Portes
- Les portes sont initialement fermées
- Deviennent franchissables une fois toutes les carottes collectées
- Permettent de passer au niveau suivant

## Niveaux
Le jeu contient 3 niveaux de difficulté croissante :
- **Niveau 1** : Découverte des mécaniques
- **Niveau 2** : Introduction des insectes
- **Niveau 3** : Défi complet

## Installation et lancement

### Prérequis
- Java 17 ou supérieur
- Gradle

### Compilation et exécution
```bash
./gradlew clean compileJava
./gradlew run
