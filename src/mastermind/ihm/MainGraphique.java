package mastermind.ihm;

public class MainGraphique {

    public static void main(String[] args) {
        // Swing exige que la fenêtre soit créée sur son fil d'affichage.
        javax.swing.SwingUtilities.invokeLater(
                () -> new FenetreJeu().setVisible(true));
    }
}