package mastermind.ihm;

import java.awt.Color;
import java.awt.Dimension;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class PionGraphique extends JLabel {

    public PionGraphique() {
        super("", SwingConstants.CENTER);      // texte vide, centré
        setOpaque(true);                        // sinon le fond coloré ne s'affiche pas
        setPreferredSize(new Dimension(42, 30));
        setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        afficher("");                           // case libre au départ
    }

    // Couleur de fond associée à chaque lettre.
    public static Color fond(String code) {
        switch (code) {
            case "R": return new Color(159, 55, 68);
            case "B": return new Color(40, 86, 139);
            case "V": return new Color(40, 113, 89);
            case "J": return new Color(255, 219, 114);
            case "O": return new Color(255, 192, 138);
            case "M": return new Color(114, 78, 135);
            default:  return Color.WHITE;       // case libre
        }
    }

    // Couleur du texte : noir sur fond clair, blanc sur fond foncé.
    public static Color encre(String code) {
        if (code.isEmpty() || code.equals("J") || code.equals("O")) {
            return Color.BLACK;
        }
        return Color.WHITE;
    }

    // Affiche une couleur, ou un point si code est vide.
    public void afficher(String code) {
        if (code.isEmpty()) {
            setText(".");
        } else {
            setText(code);
        }
        setForeground(encre(code));
        setBackground(fond(code));
    }
}
