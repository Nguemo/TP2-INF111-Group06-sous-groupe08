package controleur;

import com.chat.client.ClientChat;

import javax.swing.*;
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
    private JList<String> jlConnectes;
    public EcouteurListeConnectes(ClientChat clientChat,JList<String> jlConnectes) {
        this.clientChat = clientChat;
        this.jlConnectes = jlConnectes;
    }

    @Override
    public void mouseClicked(MouseEvent evt) {

        // VÉRIFIER si l'événement est un double-clic
        // getClickCount() retourne le nombre de clics (1 pour simple, 2 pour double, etc.)
        if (evt.getClickCount() == 2) {

            // Récupérer l'index de l'élément cliqué
            int index = jlConnectes.locationToIndex(evt.getPoint());

            // S'assurer qu'un élément valide a été double-cliqué
            if (index != -1) {

                // Récupérer l'alias sélectionné (la valeur à cet index)
                String aliasInvite = jlConnectes.getModel().getElementAt(index);

                // Protocole : JOIN <Alias_de_l'invité>
                clientChat.envoyer("JOIN " + aliasInvite);

                // Afficher une confirmation si nécessaire
                System.out.println("Invitation envoyée à : " + aliasInvite);
                // }
            }
        }
    }
}
