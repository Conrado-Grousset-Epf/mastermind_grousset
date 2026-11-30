package mastermind.modele;

import java.util.Random;

public class Verification {

    public static void main(String[] args) {
        // Test 1 : couleurs autorisées
        System.out.println(Combinaison.COULEURS.charAt(0));
        System.out.println(Combinaison.COULEURS.charAt(5));
        System.out.println(Combinaison.COULEURS.indexOf("B"));
        System.out.println(Combinaison.COULEURS.indexOf("M"));
        System.out.println(Combinaison.COULEURS.indexOf("X"));

        // Test 2 : accepter ou refuser
        System.out.println(Combinaison.estValide("r b r v"));
        System.out.println(Combinaison.estValide("RRRR"));
        System.out.println(Combinaison.estValide("RBR"));
        System.out.println(Combinaison.estValide("RBRVX"));
        System.out.println(Combinaison.estValide("R?RV"));
        System.out.println(Combinaison.estValide(""));

        // Test 3 : lire les positions
        Combinaison c = new Combinaison(Combinaison.normaliser("r b r v"));
        System.out.println(c.couleurA(0) + " " + c.couleurA(1) + " "
                + c.couleurA(2) + " " + c.couleurA(3));

        // Test 4 : tirage reproductible
        Combinaison a = Combinaison.tirer(new Random(12));
        Combinaison b = Combinaison.tirer(new Random(12));
        System.out.println(a.getCode().equals(b.getCode()) + " / "
                + Combinaison.estValide(a.getCode()));
    }
}
