package controleur;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import com.chat.client.ClientChat;

import vue.PanneauInvitations;

import javax.swing.*;

public class EcouteurInvitations implements ActionListener {

    private ClientChat clientChat;
    private PanneauInvitations panneauInvitations;

    // Constructeur : on reçoit le client et le panneau d’invitations
    public EcouteurInvitations(ClientChat clientChat, PanneauInvitations panneauInvitations) {
        this.clientChat = clientChat;
        this.panneauInvitations = panneauInvitations;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        List<String> invitations = new ArrayList<>(panneauInvitations.getElementsSelectionnes());
        if (invitations.isEmpty()) return;

        Object source = e.getSource();
        if (source instanceof JButton) {
            String cmd = ((JButton) source).getActionCommand();
           new Thread(()->{
               for (String alias : invitations) {
                   alias = alias.trim();
                   switch (cmd) {
                       case "ACCEPTER":
                           clientChat.envoyerJoinEtAttendre(alias);
                           break;
                       case "REFUSER":
                           clientChat.envoyerDeclineEtAttendre(alias);
                           break;
                   }
                   String aliasFinal = alias;
                   SwingUtilities.invokeLater(()->{
                       panneauInvitations.retirerInvitationRecue(aliasFinal);
                   });
               }
           }).start() ;
        }
    }
}