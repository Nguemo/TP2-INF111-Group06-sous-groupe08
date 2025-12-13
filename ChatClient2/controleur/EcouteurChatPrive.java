package controleur;

import com.chat.client.ClientChat;
import vue.PanneauChat;

import javax.swing.*;
import java.awt.event.ActionEvent;

/**
 *
 * @author Abdelmoumène Toudeft (Abdelmoumene.Toudeft@etsmtl.ca)
 * @version 1.0
 * @since 2023-11-01
 */
public class EcouteurChatPrive extends EcouteurChatPublic {
    private String alias;

    public EcouteurChatPrive(String alias, ClientChat clientChat, PanneauChat panneauChat) {
        super(clientChat, panneauChat);
        this.alias = alias;
    }

    @Override
    public void actionPerformed(ActionEvent evt) {
        Object source = evt.getSource();
        String action = evt.getActionCommand();

        //Gestion des boutons
        if (source instanceof JButton) {
            if ("ACCEPTER".equals(action)) {
                // Bouton pour inviter ou accepter une partie
                clientChat.envoyer("TTT " + alias);
            } else if ("REFUSER".equals(action)) {
                // Bouton pour refuser une invitation au jeu
                clientChat.envoyer("DECLINE TTT " + alias);
            }
        }
        // 2. Gestion du champ de saisie (Chat privé et commandes)
        else if (source instanceof JTextField) {
            JTextField champ = (JTextField) source;
            String texte = champ.getText();

            if (!texte.isEmpty()) {
                if ("QUIT".equals(texte)) {
                    // Commande pour quitter le salon privé
                    clientChat.envoyer("QUIT " + alias);
                } else if ("ABANDON".equals(texte)) {
                    // Commande pour abandonner la partie de Tic-Tac-Toe
                    clientChat.envoyer("ABANDON " + alias);
                } else {
                    // Message privé standard (PRV)
                    clientChat.envoyer("PRV " + alias + " " + texte);
                    panneauChat.ajouter("MOI>>" + texte);
                }
                // On vide le champ après envoi
                champ.setText("");
            }
        }
    }
}