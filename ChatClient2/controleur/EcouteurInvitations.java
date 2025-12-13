package controleur;

import com.chat.client.ClientChat;
import vue.PanneauInvitations;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Ecouteur pour les boutons d'acceptation ou de refus d'invitation.
 */
public class EcouteurInvitations implements ActionListener {
    private ClientChat client;
    private PanneauInvitations panneauInvitations;

    public EcouteurInvitations(ClientChat client, PanneauInvitations panneauInvitations) {
        this.client = client;
        this.panneauInvitations = panneauInvitations;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // ACCEPTER ou REFUSER
        String action = e.getActionCommand();

        // liste des invitations sélectionnées
        List<String> selection = panneauInvitations.getElementsSelectionnes();

        //invitation sélectionnée
        for (String alias : selection) {
            if ("ACCEPTER".equals(action)) {
                // Si on accepte, on envoie JOIN + alias
                client.envoyer("JOIN " + alias);
            } else if ("REFUSER".equals(action)) {
                // Si on refuse, on envoie DECLINE + alias
                client.envoyer("DECLINE " + alias);
            }

            //invitation de la liste graphique
            panneauInvitations.retirerInvitationRecue(alias);
        }
    }
}