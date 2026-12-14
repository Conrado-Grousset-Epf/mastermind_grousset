/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package mastermind.ihm;

import java.awt.GridLayout;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import mastermind.modele.Combinaison;
import mastermind.modele.Partie;

/**
 *
 * @author Conrado
 */
public class FenetreJeu extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FenetreJeu.class.getName());

    /**
     * Creates new form FenetreJeu
     */
        // ---------- Attributs ----------
    private final boolean demonstration;       // true = secret fixe RBRV
    private Partie partie;                      // le modèle (change à chaque "Rejouer")
    private final StringBuilder brouillon = new StringBuilder();   // couleurs en préparation
    private final LigneGraphique[] lignes = new LigneGraphique[Partie.MAX_ESSAIS];
    private final PionGraphique[] apercu = new PionGraphique[4];
    private final JButton[] boutonsCouleur = new JButton[Combinaison.COULEURS.length()];

    // ---------- Constructeurs ----------
    public FenetreJeu() {
        this(false);                            // par défaut : secret aléatoire
    }

    public FenetreJeu(boolean demonstration) {
        this.demonstration = demonstration;
        initComponents();                       // crée les composants dessinés
        construireComposants();                 // ajoute plateau, couleurs, brouillon
        nouvellePartie();                       // crée la partie et actualise l'écran
        pack();                                 // ajuste la taille de la fenêtre
        setLocationRelativeTo(null);            // centre la fenêtre à l'écran
    }

    // ---------- Construction des composants (une seule fois) ----------
    private void construireComposants() {
        // Plateau : 1 rangée d'en-têtes + 10 lignes
        zonePlateau.setLayout(new GridLayout(lignes.length + 1, 1, 0, 3));
        JPanel entete = new JPanel(new GridLayout(1, 7, 4, 0));
        String[] titres = {"Essai", "P1", "P2", "P3", "P4", "BP", "MP"};
        for (int i = 0; i < titres.length; i++) {
            entete.add(new JLabel(titres[i], SwingConstants.CENTER));
        }
        zonePlateau.add(entete);
        for (int i = 0; i < lignes.length; i++) {
            lignes[i] = new LigneGraphique(i + 1);
            zonePlateau.add(lignes[i]);
        }

        // Brouillon : 4 cases
        zoneBrouillon.setLayout(new GridLayout(1, 4, 3, 0));
        for (int i = 0; i < apercu.length; i++) {
            apercu[i] = new PionGraphique();
            zoneBrouillon.add(apercu[i]);
        }

        // 6 boutons de couleur sur 2 rangées de 3
        zoneCouleurs.setLayout(new GridLayout(2, 3, 3, 3));
        for (int i = 0; i < boutonsCouleur.length; i++) {
            final String code = String.valueOf(Combinaison.COULEURS.charAt(i));
            JButton bouton = new JButton(code);
            bouton.setBackground(PionGraphique.fond(code));
            bouton.setForeground(PionGraphique.encre(code));
            bouton.setOpaque(true);
            bouton.addActionListener(e -> ajouter(code));   // clic → ajouter cette couleur
            boutonsCouleur[i] = bouton;
            zoneCouleurs.add(bouton);
        }

        // Boutons de commande (Retirer est déjà branché par le Design)
        btnValider.addActionListener(e -> valider());
        btnRejouer.addActionListener(e -> nouvellePartie());
    }

    // ---------- Relire le modèle et mettre l'écran à jour ----------
    private void actualiser() {
        int n = partie.getNombreEssais();
        boolean fini = partie.estTerminee();

        // Les 10 lignes : essais joués puis lignes libres
        for (int i = 0; i < lignes.length; i++) {
            if (i < n) {
                lignes[i].afficher(partie.getEssai(i));
            } else {
                lignes[i].afficher(null);
            }
        }

        // Les 4 cases du brouillon
        for (int i = 0; i < apercu.length; i++) {
            if (i < brouillon.length()) {
                apercu[i].afficher(brouillon.substring(i, i + 1));
            } else {
                apercu[i].afficher("");
            }
        }

        // Activer / désactiver les commandes selon la situation
        for (int i = 0; i < boutonsCouleur.length; i++) {
            boutonsCouleur[i].setEnabled(!fini && brouillon.length() < 4);
        }
        btnRetirer.setEnabled(!fini && brouillon.length() > 0);
        btnValider.setEnabled(!fini && brouillon.length() == 4);
        btnRejouer.setEnabled(fini);

        // Textes d'état
        lblSecret.setText("Secret : " + partie.getSecretRevele());
        if (!fini) {
            lblEtat.setText("Essai " + (n + 1) + " sur " + Partie.MAX_ESSAIS);
        } else if (partie.getEtat().equals("gagnee")) {
            lblEtat.setText("Victoire en " + n + " essai(s)");
        } else {
            lblEtat.setText("Perdu en " + n + " essais");
        }
    }

    // ---------- Actions du joueur ----------
    private void ajouter(String code) {
        if (partie.estTerminee() || brouillon.length() >= 4) {
            return;
        }
        brouillon.append(code);
        actualiser();
    }

    private void retirer() {
        if (partie.estTerminee() || brouillon.length() == 0) {
            return;
        }
        brouillon.deleteCharAt(brouillon.length() - 1);
        actualiser();
    }

    private void valider() {
        if (partie.proposer(brouillon.toString())) {
            brouillon.setLength(0);             // proposition acceptée : on vide le brouillon
        }
        actualiser();
    }

    private void nouvellePartie() {
        Combinaison secret;
        if (demonstration) {
            secret = new Combinaison("RBRV");
        } else {
            secret = Combinaison.tirer(new Random());
        }
        partie = new Partie(secret);
        brouillon.setLength(0);
        actualiser();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        zonePlateau = new javax.swing.JPanel();
        zoneCouleurs = new javax.swing.JPanel();
        zoneBrouillon = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        lblEtat = new javax.swing.JLabel();
        lblSecret = new javax.swing.JLabel();
        btnRetirer = new javax.swing.JButton();
        btnValider = new javax.swing.JButton();
        btnRejouer = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Mastermind");

        javax.swing.GroupLayout zonePlateauLayout = new javax.swing.GroupLayout(zonePlateau);
        zonePlateau.setLayout(zonePlateauLayout);
        zonePlateauLayout.setHorizontalGroup(
            zonePlateauLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        zonePlateauLayout.setVerticalGroup(
            zonePlateauLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 600, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout zoneCouleursLayout = new javax.swing.GroupLayout(zoneCouleurs);
        zoneCouleurs.setLayout(zoneCouleursLayout);
        zoneCouleursLayout.setHorizontalGroup(
            zoneCouleursLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 239, Short.MAX_VALUE)
        );
        zoneCouleursLayout.setVerticalGroup(
            zoneCouleursLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 80, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout zoneBrouillonLayout = new javax.swing.GroupLayout(zoneBrouillon);
        zoneBrouillon.setLayout(zoneBrouillonLayout);
        zoneBrouillonLayout.setHorizontalGroup(
            zoneBrouillonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        zoneBrouillonLayout.setVerticalGroup(
            zoneBrouillonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 42, Short.MAX_VALUE)
        );

        jLabel1.setText("Couleurs");

        jLabel2.setText("Proposition en préparation");

        lblEtat.setText("Essai 1 sur 10");

        lblSecret.setText("Secret : ????");

        btnRetirer.setText("Retirer le dernier");
        btnRetirer.addActionListener(this::btnRetirerActionPerformed);

        btnValider.setText("Valider");

        btnRejouer.setText("Rejouer");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(zonePlateau, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(zoneCouleurs, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(zoneBrouillon, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(98, 98, 98)
                                        .addComponent(jLabel1))))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(101, 101, 101)
                                        .addComponent(jLabel2))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(18, 18, 18)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(lblSecret, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(lblEtat, javax.swing.GroupLayout.DEFAULT_SIZE, 201, Short.MAX_VALUE))))
                                .addGap(0, 36, Short.MAX_VALUE)))
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnValider)
                            .addComponent(btnRetirer)
                            .addComponent(btnRejouer))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(zonePlateau, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 85, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(zoneCouleurs, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(zoneBrouillon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35)
                .addComponent(lblEtat)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSecret)
                .addGap(48, 48, 48)
                .addComponent(btnRetirer)
                .addGap(18, 18, 18)
                .addComponent(btnValider)
                .addGap(18, 18, 18)
                .addComponent(btnRejouer)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRetirerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRetirerActionPerformed
        retirer();
    }//GEN-LAST:event_btnRetirerActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FenetreJeu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRejouer;
    private javax.swing.JButton btnRetirer;
    private javax.swing.JButton btnValider;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel lblEtat;
    private javax.swing.JLabel lblSecret;
    private javax.swing.JPanel zoneBrouillon;
    private javax.swing.JPanel zoneCouleurs;
    private javax.swing.JPanel zonePlateau;
    // End of variables declaration//GEN-END:variables
}
