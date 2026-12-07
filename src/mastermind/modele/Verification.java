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

        // Test 5 : jalon 2, tableau de régression
        System.out.println("--- Jalon 2 ---");
        tester("RBRV", "RBRV");
        tester("RBRV", "JJOO");
        tester("RBRV", "RRRR");
        tester("RBRV", "BRRR");
        tester("RBRV", "BRVR");
        tester("RBVJ", "BBOO");
        tester("RRBB", "BBRR");
        tester("RRRR", "RBBB");
        tester("RBVJ", "RBVM");
        tester("RBVJ", "OBOO");

        // Test 6 : enchaîner les appels
        tester("RBRV", "BRRR");
        tester("RBRV", "JJOO");
        tester("RBRV", "BRRR");
    }

    // Évalue un cas et affiche le résultat.
    private static void tester(String secret, String proposition) {
        Resultat r = Evaluateur.evaluer(new Combinaison(secret),
                                        new Combinaison(proposition));
        System.out.println(secret + " / " + proposition + " -> "
                + r.getBienPlaces() + " BP, " + r.getMalPlaces() + " MP");
    }
}
