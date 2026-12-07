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

        // Test 7 : protéger le compteur et le secret
        System.out.println("--- Jalon 4 ---");
        Partie p1 = new Partie(new Combinaison("RBRV"));
        System.out.println("Secret public : " + p1.getSecretRevele());
        boolean ok = p1.proposer("XYZ");
        System.out.println(ok + " / " + p1.getNombreEssais());
        ok = p1.proposer("b r r r");
        System.out.println(ok + " / " + p1.getNombreEssais());
        System.out.println(decrire(p1.getEssai(0)));

        // Test 8 : gagner au dixième essai
        Partie p2 = new Partie(new Combinaison("RBRV"));
        for (int i = 0; i < 9; i++) {
            p2.proposer("JJOO");
        }
        p2.proposer("RBRV");
        System.out.println(p2.getEtat() + " / " + p2.getNombreEssais()
                + " / " + p2.getSecretRevele());
        ok = p2.proposer("JJOO");                    // partie finie : refusé
        System.out.println(ok + " / " + p2.getNombreEssais());
        System.out.println(decrire(p2.getEssai(9)));

        // Test 9 : épuiser les essais
        Partie p3 = new Partie(new Combinaison("RBRV"));
        for (int i = 0; i < 10; i++) {
            p3.proposer("JJOO");
        }
        System.out.println(p3.getEtat() + " / " + p3.getNombreEssais()
                + " / " + p3.getSecretRevele());
        System.out.println(decrire(p3.getEssai(0)));
        System.out.println(decrire(p3.getEssai(9)));
    }

    // Évalue un cas et affiche le résultat.
    private static void tester(String secret, String proposition) {
        Resultat r = Evaluateur.evaluer(new Combinaison(secret),
                                        new Combinaison(proposition));
        System.out.println(secret + " / " + proposition + " -> "
                + r.getBienPlaces() + " BP, " + r.getMalPlaces() + " MP");
    }

    // Transforme un essai en texte "CODE / BP / MP".
    private static String decrire(Essai e) {
        return e.getProposition().getCode() + " / "
                + e.getResultat().getBienPlaces() + " / "
                + e.getResultat().getMalPlaces();
    }
}