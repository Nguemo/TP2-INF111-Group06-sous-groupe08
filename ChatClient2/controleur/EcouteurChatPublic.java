package controleur;

import com.chat.client.ClientChat;
import vue.PanneauChat;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author Abdelmoumène Toudeft (Abdelmoumene.Toudeft@etsmtl.ca)
 * @version 1.0
 * @since 2023-11-01
 */
public class EcouteurChatPublic implements ActionListener {
    protected ClientChat clientChat;
    protected PanneauChat panneauChat;

    public EcouteurChatPublic(ClientChat clientChat, PanneauChat panneauChat) {
        this.clientChat = clientChat;
        this.panneauChat = panneauChat;
    }

    @Override
    public void actionPerformed(ActionEvent evt) {
        Object source = evt.getSource();

        // 1. Vérifie si la source est un champ de texte
        if (source instanceof JTextField) {
            JTextField champ = (JTextField) source;
            String texte = champ.getText();
            //Vérifie si le texte n'est pas vide
            if (!texte.isEmpty()) {
                clientChat.envoyer("MSG " + texte);
                // Ajoute au panneau de chat précédé de MOI
                panneauChat.ajouter("MOI>>" + texte);
                //  Vider le champ de texte.
                champ.setText("");
            }
        }
    }
}