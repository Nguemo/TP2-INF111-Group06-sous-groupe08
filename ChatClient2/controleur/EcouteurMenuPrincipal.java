package controleur;

import com.chat.client.ClientChat;
import vue.PanneauConfigServeur;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author Abdelmoumène Toudeft (Abdelmoumene.Toudeft@etsmtl.ca)
 * @version 1.0
 * @since 2023-11-01
 */
public class EcouteurMenuPrincipal implements ActionListener {
    private ClientChat clientChat;
    private JFrame fenetre;

    public EcouteurMenuPrincipal(ClientChat clientChat, JFrame fenetre) {
        this.clientChat = clientChat;
        this.fenetre = fenetre;
    }

    @Override
    public void actionPerformed(ActionEvent evt) {
        Object source = evt.getSource();
        String action;
        String alias;
        int res;
        boolean recommencer;
        if (source instanceof JMenuItem) {
            action = ((JMenuItem)source).getActionCommand();

            switch (action) {
                case "CONNECTER":
                    if (!clientChat.isConnecte()) {
                        if (!clientChat.connecter())
                            JOptionPane.showMessageDialog(fenetre,"Le serveur ne répond pas");
                    }
                    break;
                case "DECONNECTER":
                    if (!clientChat.isConnecte())
                        break;
                    res = JOptionPane.showConfirmDialog(fenetre, "Vous allez vous déconnecter",
                            "Confirmation Déconnecter",
                            JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
                    if (res == JOptionPane.OK_OPTION){
                        clientChat.deconnecter();
                    }
                    break;
                case "CONFIGURER":
                    PanneauConfigServeur pcs = new PanneauConfigServeur(clientChat.getAdrServeur(), clientChat.getPortServeur());
                    recommencer = true;
                    do {
                        res = JOptionPane.showConfirmDialog(fenetre, pcs, "Configuration serveur", JOptionPane.OK_CANCEL_OPTION);
                        if (res == JOptionPane.OK_OPTION) {
                            // On récupère l'adresse
                            clientChat.setAdrServeur(pcs.getAdresseServeur());
                            // Try - Catch
                            try {
                                int port = Integer.parseInt(pcs.getPortServeur());
                                // verification
                                if (port >= 1 && port <= 65535) {
                                    clientChat.setPortServeur(port);
                                    recommencer = false;
                                } else {
                                    JOptionPane.showMessageDialog(fenetre, "Le port doit être un entier entre 1 et 65535");
                                }
                            } catch (NumberFormatException exp) {
                                JOptionPane.showMessageDialog(fenetre, "Le port ("
                                        + pcs.getPortServeur() + ") doit être un entier valide");
                            }
                        } else {
                            // L'utilisateur a annulé
                            recommencer = false;
                        }
                    } while (recommencer);
                    break;
                case "QUITTER":
                    if (clientChat.isConnecte()) {
                        res = JOptionPane.showConfirmDialog(fenetre, "Vous allez vous déconnecter",
                                "Confirmation Quitter",
                                JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
                        if (res == JOptionPane.OK_OPTION){
                            clientChat.deconnecter();
                            System.exit(0);
                        }
                    }
                    else
                        System.exit(0);
                    break;
            }
        }
    }
}