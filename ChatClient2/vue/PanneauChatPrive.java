package vue;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 *
 * @author Abdelmoumène Toudeft (Abdelmoumene.Toudeft@etsmtl.ca)
 * @version 1.0
 * @since 2023-11-01
 */
public class PanneauChatPrive extends PanneauChat {
    private JButton bAccepterOuInviter,bInviter, bRefuser;
    private FenetreTicTacToe fenetreTicTacToe;
    public PanneauChatPrive() {
        super(); // constructeur de PanneauChat
        bAccepterOuInviter = new JButton("Inviter TTT");
        bRefuser = new JButton("Refuser");

        bAccepterOuInviter.setActionCommand("ACCEPTER");
        bRefuser.setActionCommand("REFUSER");

        // Création des boutons
        bInviter = new JButton("Inviter Tic-Tac-Toe");
        bRefuser = new JButton("Refuser");
        bRefuser.setVisible(false); // caché pour le moment
        // Panel pour les boutons
        JPanel pNord = new JPanel();
        pNord.add(bInviter);
        pNord.add(bRefuser);

        // Ajouter le panel en haut
        this.add(pNord, BorderLayout.NORTH);

        //à compléter

    }
    public JButton getBtnInviter() {
        return bInviter;
    }

    public JButton getBtnRefuser() {
        return bRefuser;
    }
    @Override
    public void setEcouteur(ActionListener ecouteur) {
        super.setEcouteur(ecouteur);
        bAccepterOuInviter.addActionListener(ecouteur);
        bRefuser.addActionListener(ecouteur);
    }
    // Méthode appelée lorsqu'une invitation à jouer est reçue
    public void invitationAJouerRecue() {
        bInviter.setText("Accepter"); // changer le texte du premier bouton
        bRefuser.setVisible(true);     // afficher le bouton Refuser
    }

    // Méthode appelée lorsqu'une invitation est annulée ou terminée
    public void invitationAJouerAnnulee() {
        bInviter.setText("Inviter TTT"); // remettre le texte du premier bouton
        bRefuser.setVisible(false);       // cacher le bouton Refuser
    }

    public void setFenetreJeu(FenetreTicTacToe fenetreTicTacToe) {
        if (this.fenetreTicTacToe !=null){
            this.fenetreTicTacToe.setVisible(false);
            this.fenetreTicTacToe.dispose();
        }
        this.fenetreTicTacToe = fenetreTicTacToe;
    }
    public FenetreTicTacToe getFenetreJeu() {
        return this.fenetreTicTacToe;
    }
}