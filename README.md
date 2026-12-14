# Mastermind

Projet CPO - EPF

Auteur : Conrado Grousset (GitHub : Conrado-Grousset-Epf)

JDK : 26

## Lancement

- Interface graphique : lancer `mastermind.ihm.MainGraphique`
- Console : lancer `mastermind.console.MainConsole`
- Option `--demo` (dans Properties > Run > Arguments) : fixe le secret à RBRV pour les tests

## Règles

L'ordinateur cache 4 pions parmi 6 couleurs (R B V J O M), répétitions autorisées.
Le joueur a 10 essais. Chaque essai reçoit une réponse :
- BP : pions de la bonne couleur à la bonne position
- MP : pions de la bonne couleur à une autre position

## Organisation du code

- `mastermind.modele` : règles du jeu (Combinaison, Resultat, Evaluateur, Essai, Partie)
- `mastermind.console` : jeu au clavier (MainConsole)
- `mastermind.ihm` : interface graphique (FenetreJeu, LigneGraphique, PionGraphique, MainGraphique)