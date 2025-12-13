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
    private JButton bAccepterOuInviter, bRefuser;
    private FenetreTicTacToe fenetreTicTacToe;

    public PanneauChatPrive() {
        bAccepterOuInviter = new JButton("Inviter TTT");
        bRefuser = new JButton("Refuser");

        bAccepterOuInviter.setActionCommand("ACCEPTER");
        bRefuser.setActionCommand("REFUSER");

        // Création d'un panneau au nord pour les boutons de jeu
        JPanel pNord = new JPanel();
        pNord.add(bAccepterOuInviter);
        pNord.add(bRefuser);

        // Ajout au panneau principal
        this.add(pNord, BorderLayout.NORTH);

        //bouton Refuser au départ
        bRefuser.setVisible(false);
    }

    @Override
    public void setEcouteur(ActionListener ecouteur) {
        super.setEcouteur(ecouteur);
        bAccepterOuInviter.addActionListener(ecouteur);
        bRefuser.addActionListener(ecouteur);
    }

    public void invitationAJouerRecue() {
        // On change le texte pour permettre d'accepter l'invitation
        bAccepterOuInviter.setText("Accepter");
        // On affiche le bouton pour refuser
        bRefuser.setVisible(true);
    }
    public void invitationAJouerAnnulee() {
        // On remet le texte par défaut
        bAccepterOuInviter.setText("Inviter TTT");
        // On cache le bouton Refuser
        bRefuser.setVisible(false);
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