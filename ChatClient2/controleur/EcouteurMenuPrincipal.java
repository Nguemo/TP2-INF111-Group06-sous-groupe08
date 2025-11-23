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
                        //notification observateur de la deconnexion
                        clientChat.notifierObservateurs();

                    }
                    break;


                case "CONFIGURER":
                    PanneauConfigServeur pcs = new PanneauConfigServeur(clientChat.getAdrServeur(),clientChat.getPortServeur());
                    recommencer = true;
                    do {
                        // Afficher la boîte de dialogue de configuration
                        res = JOptionPane.showConfirmDialog(fenetre, pcs, "Configuration serveur", JOptionPane.OK_CANCEL_OPTION);

                        // Si l'utilisateur clique sur OK
                        if (res == JOptionPane.OK_OPTION) {
                            String portStr = pcs.getPortServeur();
                            int port = -1; // Initialiser le port à une valeur invalide

                            try {
                                port = Integer.parseInt(portStr);

                                //  Validation de la plage du port (entre 1 et 65535)
                                if (port >= 1 && port <= 65535) {
                                    // C'est un entier et il est dans la plage valide
                                    clientChat.setAdrServeur(pcs.getAdresseServeur());
                                    clientChat.setPortServeur(port);
                                    recommencer = false; // Sortir de la boucle
                                } else {
                                    // Port hors de la plage
                                    JOptionPane.showMessageDialog(fenetre,
                                            "Le port (" + portStr + ") doit être un entier compris entre 1 et 65535.",
                                            "Erreur de Port",
                                            JOptionPane.ERROR_MESSAGE);
                                    recommencer = true; // Continuer la boucle
                                }

                            } catch (NumberFormatException exp) {
                                // 2Gestion d'exception : pas un entier
                                JOptionPane.showMessageDialog(fenetre,
                                        "Le port (" + portStr + ") doit être un entier valide.",
                                        "Erreur de Format",
                                        JOptionPane.ERROR_MESSAGE);
                                recommencer = true; // Continuer la boucle
                            }
                        } else {
                            // L'utilisateur a cliqué sur ANNULER ou fermé la boîte
                            recommencer = false; // Sortir de la boucle sans rien modifier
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