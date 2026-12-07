package mastermind.modele;

public class Evaluateur {

    public static Resultat evaluer(Combinaison secret, Combinaison proposition) {
        int bienPlaces = 0;
        int malPlaces = 0;

        // Une case par couleur, dans l'ordre de COULEURS (R B V J O M).
        // Ex : resteSecret[0] = nombre de rouges du secret pas encore appariés.
        int nbCouleurs = Combinaison.COULEURS.length();
        int[] resteSecret = new int[nbCouleurs];
        int[] resteProposition = new int[nbCouleurs];

        // PREMIER PASSAGE : comparer position par position.
        for (int i = 0; i < secret.getCode().length(); i++) {
            String s = secret.couleurA(i);
            String p = proposition.couleurA(i);
            if (s.equals(p)) {
                bienPlaces++;                       // paire exacte : ces 2 pions ont servi
            } else {
                // pions non appariés : on les compte par couleur
                resteSecret[Combinaison.COULEURS.indexOf(s)]++;
                resteProposition[Combinaison.COULEURS.indexOf(p)]++;
            }
        }

        // SECOND PASSAGE : pour chaque couleur, combien de paires possibles ?
        for (int c = 0; c < nbCouleurs; c++) {
            malPlaces += Math.min(resteSecret[c], resteProposition[c]);
        }

        return new Resultat(bienPlaces, malPlaces);
    }
}