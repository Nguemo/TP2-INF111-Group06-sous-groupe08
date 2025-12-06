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
        // 1. Gestion du champ texte (comme dans chat public)
        super.actionPerformed(evt);

        // 2. Gestion des boutons Tic-Tac-Toe
        if (evt.getSource() instanceof JButton) {
            JButton bouton = (JButton) evt.getSource();
            String cmd = bouton.getText();

            switch (cmd) {
                case "Inviter Tic-Tac-Toe":
                    // Envoyer commande INVITE au serveur avec l’alias du destinataire
                    clientChat.envoyer("INVITE_TTT " + alias);

                    // Afficher le bouton "Refuser" si besoin
                    if (panneauChat instanceof PanneauChatPrive) {
                        ((PanneauChatPrive) panneauChat).getBtnRefuser().setVisible(true);
                    }
                    break;

                case "Refuser":
                    // Envoyer commande REFUSE_TTT au serveur
                    clientChat.envoyer("REFUSE_TTT " + alias);

                    // Cacher le bouton Refuser après action
                    bouton.setVisible(false);
                    break;
            }
        }
    }

}