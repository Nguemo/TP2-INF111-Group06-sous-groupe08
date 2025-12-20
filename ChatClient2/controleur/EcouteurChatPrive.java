package controleur;

import com.chat.client.ClientChat;
import vue.PanneauChat;
import vue.PanneauChatPrive;

import javax.swing.*;
import java.awt.*;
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
        System.out.println("Action reçue : " + source);

        // --- Gestion des boutons Tic-Tac-Toe ---
        if (source instanceof JButton) {

            JButton bouton = (JButton) source;

            if (panneauChat instanceof PanneauChatPrive) {
                PanneauChatPrive pc = (PanneauChatPrive) panneauChat;

                if (source == pc.getBtnInviter()) {
                    // Inviter OU accepter
                    clientChat.envoyer("TTT " + alias);
                    return;
                }

                if (source == pc.getBtnRefuser()) {
                    clientChat.envoyer("DECLINE " + alias);
                    pc.invitationAJouerAnnulee();
                    return;
                }
            }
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