package mastermind.ihm;

import javax.swing.SwingUtilities;

public class MainGraphique {

    public static void main(String[] args) {
        // Même convention que la console : --demo fixe le secret à RBRV.
        boolean demo = args.length > 0 && args[0].equals("--demo");
        SwingUtilities.invokeLater(() -> new FenetreJeu(demo).setVisible(true));
    }
}