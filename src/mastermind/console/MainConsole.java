package mastermind.console;

import java.util.Random;
import java.util.Scanner;
import mastermind.modele.Combinaison;
import mastermind.modele.Essai;
import mastermind.modele.Partie;

public class MainConsole {

    public static void main(String[] args) {
        // 1. Choisir le secret AVANT la boucle
        Combinaison secret;
        if (args.length > 0 && args[0].equals("--demo")) {
            secret = new Combinaison("RBRV");          // secret fixe pour les tests
            System.out.println("Mode démonstration : secret fixé.");
        } else {
            secret = Combinaison.tirer(new Random());   // vrai jeu : secret aléatoire
        }

        // Une seule partie et un seul Scanner pour tout le programme
        Partie partie = new Partie(secret);
        Scanner clavier = new Scanner(System.in);

        while (true) {
            // 2. Afficher le plateau AU DÉBUT de chaque tour
            afficherPlateau(partie);
            System.out.println("Essais utilisés : " + partie.getNombreEssais()
                    + " / " + Partie.MAX_ESSAIS
                    + "     Secret : " + partie.getSecretRevele());

            // 3. Fin de partie : message, secret, sortie de la boucle
            if (partie.estTerminee()) {
                if (partie.getEtat().equals("gagnee")) {
                    System.out.println("Gagné en " + partie.getNombreEssais() + " essai(s) !");
                } else {
                    System.out.println("Perdu : plus d'essais disponibles.");
                }
                System.out.println("Le secret était : " + partie.getSecretRevele());
                break;
            }

            // 4. Demander une proposition
            System.out.println("Couleurs : R B V J O M");
            System.out.print("Votre proposition (4 couleurs) : ");
            if (!clavier.hasNextLine()) {               // entrée fermée
                System.out.println();
                System.out.println("Entrée fermée, fin du programme.");
                break;
            }
            String saisie = clavier.nextLine();

            // 5. Transmettre au modèle, qui décide
            if (!partie.proposer(saisie)) {
                System.out.println("Entrez quatre couleurs parmi R, B, V, J, O, M");
            }
        }
        clavier.close();
    }

    // Affiche l'en-tête et les 10 lignes du plateau.
    public static void afficherPlateau(Partie partie) {
        System.out.println();
        System.out.println("Essai   Proposition   BP  MP");
        for (int i = 0; i < Partie.MAX_ESSAIS; i++) {
            if (i < partie.getNombreEssais()) {
                afficherLigne(i + 1, partie.getEssai(i));   // ligne jouée
            } else {
                afficherLigne(i + 1, null);                 // ligne libre
            }
        }
    }

    // Affiche une ligne du plateau. essai == null signifie "ligne libre".
    public static void afficherLigne(int numero, Essai essai) {
        String pions;
        String bp;
        String mp;

        if (essai == null) {
            pions = ". . . .";
            bp = "-";
            mp = "-";
        } else {
            Combinaison p = essai.getProposition();
            pions = p.couleurA(0) + " " + p.couleurA(1) + " "
                  + p.couleurA(2) + " " + p.couleurA(3);
            bp = String.valueOf(essai.getResultat().getBienPlaces());
            mp = String.valueOf(essai.getResultat().getMalPlaces());
        }

        System.out.println(String.format("%5d   %-11s   %2s  %2s",
                numero, pions, bp, mp));
    }
}