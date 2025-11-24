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
        //à compléter
        // VÉRIFIER si la source est bien le champ de texte (JTextField)
        if (evt.getSource() instanceof JTextField) {

            JTextField champDeSaisie = (JTextField) evt.getSource();

            // Récupérer le texte saisi et vérifier s'il n'est pas vide
            String message = champDeSaisie.getText();

            // La méthode trim() supprime les espaces blancs au début et à la fin.
            if (!message.trim().isEmpty()) {

                // Envoyer au serveur précédé de la commande MSG
                // Supposons que client.envoyer() envoie une chaîne au serveur
                clientChat.envoyer("MSG " + message);

                // Ajouter au panneau de chat précédé de MOI>>
                // L'espace est important après 'MOI>>'
                panneauChat.ajouter("MOI>> " + message);

                // Vider le champ de texte (effacer le texte saisi)
                champDeSaisie.setText("");
            }
        }
    }
}