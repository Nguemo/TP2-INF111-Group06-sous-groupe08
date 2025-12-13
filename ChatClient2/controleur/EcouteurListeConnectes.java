package controleur;

import com.chat.client.ClientChat;

import javax.swing.*; // Nécessaire pour JList
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 *
 * @author Abdelmoumène Toudeft (Abdelmoumene.Toudeft@etsmtl.ca)
 * @version 1.0
 * @since 2023-11-01
 */
public class EcouteurListeConnectes extends MouseAdapter {

    private ClientChat clientChat;
    public EcouteurListeConnectes(ClientChat clientChat) {
        this.clientChat = clientChat;
    }

    @Override
    public void mouseClicked(MouseEvent evt) {
        // --- QUESTION 3.1 ---
        // 1. Vérifier si c'est un double-clic
        if (evt.getClickCount() == 2) {
            Object source = evt.getSource();

            // 2. Vérifier que la source est bien une JList
            if (source instanceof JList) {
                JList<String> liste = (JList<String>) source;

                // 3. Récupérer l'alias sélectionné
                String alias = liste.getSelectedValue();

                // 4. Envoyer la demande d'invitation au serveur si un alias est sélectionné
                if (alias != null) {
                    clientChat.envoyer("JOIN " + alias);
                }
            }
        }
    }
}