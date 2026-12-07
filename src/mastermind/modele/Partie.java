package mastermind.modele;

import java.util.ArrayList;

public class Partie {

    // Nombre maximal d'essais. public : la console et la fenêtre l'affichent.
    public static final int MAX_ESSAIS = 10;

    private final Combinaison secret;          // ne change jamais pendant la partie
    private final ArrayList<Essai> essais;     // l'historique, qui grandit
    private String etat;                       // "en cours", "gagnee" ou "perdue"

    public Partie(Combinaison secret) {
        this.secret = secret;
        this.essais = new ArrayList<>();       // historique vide au départ
        this.etat = "en cours";
    }

    // La SEULE méthode qui modifie la partie.
    public boolean proposer(String saisie) {
        // 1. Contrôles AVANT toute modification
        if (estTerminee() || !Combinaison.estValide(saisie)) {
            return false;                      // rien n'a changé
        }

        // 2. Évaluer et enregistrer exactement une ligne
        Combinaison proposition = new Combinaison(Combinaison.normaliser(saisie));
        Resultat resultat = Evaluateur.evaluer(secret, proposition);
        essais.add(new Essai(proposition, resultat));

        // 3. Décider APRÈS l'enregistrement : victoire d'abord, puis épuisement
        if (resultat.getBienPlaces() == secret.getCode().length()) {
            etat = "gagnee";
        } else if (essais.size() == MAX_ESSAIS) {
            etat = "perdue";
        }
        return true;                           // la proposition a été jouée
    }

    public int getNombreEssais() {
        return essais.size();
    }

    public Essai getEssai(int i) {
        return essais.get(i);
    }

    public String getEtat() {
        return etat;
    }

    public boolean estTerminee() {
        return etat.equals("gagnee") || etat.equals("perdue");
    }

    // "????" pendant la partie, le vrai code une fois terminée.
    public String getSecretRevele() {
        if (estTerminee()) {
            return secret.getCode();
        }
        return "????";
    }
}