package mastermind.modele;

import java.util.Random;

public class Combinaison {

    // Les 6 couleurs autorisées. static = partagé par toute la classe,
    // final = ne change jamais. Public car l'interface graphique en a besoin.
    public static final String COULEURS = "RBVJOM";

    // Nombre de pions dans une combinaison (évite d'écrire "4" partout).
    private static final int TAILLE = 4;

    // Les 4 lettres (ex : "RBRV"). private final = personne ne peut la
    // modifier après la construction : la combinaison est immuable.
    private final String code;

    public Combinaison(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    // Renvoie la lettre à une position (0 à 3) sous forme de String.
    public String couleurA(int position) {
        return code.substring(position, position + 1);
    }

    // Transforme " r b r v " en "RBRV". static : pas besoin d'une
    // combinaison existante pour nettoyer une saisie.
    public static String normaliser(String saisie) {
        if (saisie == null) {
            return "";
        }
        return saisie.replace(" ", "").toUpperCase();   // " " = UN espace
    }

    // Vrai seulement si la saisie nettoyée fait 4 lettres autorisées.
    public static boolean estValide(String saisie) {
        String s = normaliser(saisie);
        if (s.length() != TAILLE) {
            return false;          // tester la longueur AVANT de lire les lettres
        }
        for (int i = 0; i < TAILLE; i++) {
            String lettre = s.substring(i, i + 1);
            if (COULEURS.indexOf(lettre) == -1) {
                return false;      // -1 = lettre absente de "RBVJOM"
            }
        }
        return true;
    }

    // Tire 4 couleurs au hasard, répétitions autorisées.
    public static Combinaison tirer(Random hasard) {
        String resultat = "";
        for (int i = 0; i < TAILLE; i++) {
            int indice = hasard.nextInt(COULEURS.length()); // 0 à 5
            resultat = resultat + COULEURS.charAt(indice);
        }
        return new Combinaison(resultat);
    }
}
