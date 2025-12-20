package controleur;

import com.chat.client.ClientChat;
import vue.PanneauChat;
import vue.PanneauChatPrive;

import javax.swing.*;
import java.awt.event.ActionEvent;

/**
 *
 * @author Abdelmoumène Toudeft (Abdelmoumene.Toudeft@etsmtl.ca)
 * @version 1.0
 * @since 2023-11-01
 */
public class  EcouteurChatPrive extends EcouteurChatPublic {
    private String alias;
    public EcouteurChatPrive(String alias, ClientChat clientChat, PanneauChat panneauChat) {
        super(clientChat, panneauChat);
        this.alias = alias;
    }
    //à compléter (redéfinir la méthode actionPerformed())

    @Override
    public void actionPerformed(ActionEvent evt) {
        Object source = evt.getSource();

        // --- Gestion des boutons Tic-Tac-Toe ---
        if (source instanceof JButton && panneauChat instanceof PanneauChatPrive) {
            JButton bouton = (JButton) source;
            PanneauChatPrive panneauPrive = (PanneauChatPrive) panneauChat;

            if (bouton == panneauPrive.getBtnInviter()) {
                // Inviter ou accepter la partie
                clientChat.envoyer("TTT " + alias);
                panneauPrive.getBtnRefuser().setVisible(true); // montrer le bouton refuser
            } else if (bouton == panneauPrive.getBtnRefuser()) {
                // Refuser la partie
                clientChat.envoyer("DECLINE " + alias);
                panneauPrive.invitationAJouerAnnulee(); // réinitialiser les boutons
            }
            return; // boutons gérés → sortir
        }

        // --- Gestion du champ texte ---
        if (source instanceof JTextField) {
            JTextField champ = (JTextField) source;
            String texte = champ.getText().trim();
            if (texte.isEmpty()) return;

            switch (texte.toUpperCase()) {
                case "QUIT":
                    clientChat.envoyer("QUIT " + alias);
                    break;
                case "ABANDON":
                    clientChat.envoyer("ABANDON " + alias);
                    break;
                default:
                    clientChat.envoyer("PRV " + alias + " " + texte);
                    panneauChat.ajouter("MOI >> " + texte);
                    break;
            }

            champ.setText(""); // vider le champ après envoi
        }
    }

}