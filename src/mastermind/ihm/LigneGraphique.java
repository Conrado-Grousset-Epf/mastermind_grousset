package mastermind.ihm;

import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import mastermind.modele.Essai;

public class LigneGraphique extends JPanel {

    private final PionGraphique[] pions = new PionGraphique[4];
    private final JLabel bp = new JLabel("-", SwingConstants.CENTER);
    private final JLabel mp = new JLabel("-", SwingConstants.CENTER);

    public LigneGraphique(int numero) {
        // 1 rangée, 7 colonnes : numéro, 4 pions, BP, MP
        setLayout(new GridLayout(1, 7, 4, 0));
        add(new JLabel(String.valueOf(numero), SwingConstants.CENTER));
        for (int i = 0; i < pions.length; i++) {
            pions[i] = new PionGraphique();
            add(pions[i]);
        }
        add(bp);
        add(mp);
    }

    // Affiche un essai joué, ou une ligne libre si essai == null.
    public void afficher(Essai essai) {
        if (essai == null) {
            for (int i = 0; i < pions.length; i++) {
                pions[i].afficher("");
            }
            bp.setText("-");
            mp.setText("-");
        } else {
            for (int i = 0; i < pions.length; i++) {
                pions[i].afficher(essai.getProposition().couleurA(i));
            }
            bp.setText(String.valueOf(essai.getResultat().getBienPlaces()));
            mp.setText(String.valueOf(essai.getResultat().getMalPlaces()));
        }
    }
}