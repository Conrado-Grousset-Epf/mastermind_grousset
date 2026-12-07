package mastermind.console;

import java.util.ArrayList;
import mastermind.modele.Combinaison;
import mastermind.modele.Essai;
import mastermind.modele.Evaluateur;
import mastermind.modele.Resultat;

public class MainConsole {

    public static void main(String[] args) {
        // --- Démonstration du jalon 3 (sera remplacée au jalon 5) ---
        Combinaison secret = new Combinaison("RBRV");
        String[] codes = {"JJOO", "RRRR", "BRRR"};

        // Liste qui grandit à chaque essai (taille non fixée à l'avance).
        ArrayList<Essai> essais = new ArrayList<>();

        for (int i = 0; i < codes.length; i++) {
            Combinaison proposition = new Combinaison(codes[i]);
            Resultat resultat = Evaluateur.evaluer(secret, proposition);
            essais.add(new Essai(proposition, resultat));
        }

        // Relire la deuxième ligne : indice 1 (la liste commence à 0).
        Essai deuxieme = essais.get(1);
        System.out.println("Ligne 2 : " + deuxieme.getProposition().getCode()
                + " / " + deuxieme.getResultat().getBienPlaces()
                + " / " + deuxieme.getResultat().getMalPlaces());
        System.out.println();

        // Afficher les 10 lignes du plateau.
        System.out.println("Essai   Proposition   BP  MP");
        for (int i = 0; i < 10; i++) {
            if (i < essais.size()) {
                afficherLigne(i + 1, essais.get(i));   // ligne jouée
            } else {
                afficherLigne(i + 1, null);            // ligne encore libre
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