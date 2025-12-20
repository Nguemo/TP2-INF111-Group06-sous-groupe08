package vue;

import com.chat.client.ClientChat;
import controleur.EcouteurChatPrive;
import controleur.EcouteurChatPublic;
import controleur.EcouteurInvitations;
import controleur.EcouteurListeConnectes;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 *
 * @author Abdelmoumène Toudeft (Abdelmoumene.Toudeft@etsmtl.ca)
 * @version 1.0
 * @since 2023-11-01
 */
public class PanneauPrincipal  extends JPanel {
    private ClientChat clientChat;
    private DefaultListModel<String> connectes;
    private JList<String> jlConnectes;
    private PanneauChat panneauChatPublic ;
    private PanneauInvitations panneauInvitations;
    private JDesktopPane bureau;
    private Map<String, PanneauChatPrive> panneauxPrives;
    private int decalageFenetre = 0;

    public PanneauPrincipal(ClientChat clientChat) {
        this.clientChat = clientChat;

        panneauChatPublic = new PanneauChat();
        panneauChatPublic.setBorder(BorderFactory.createTitledBorder("Salon de chat public"));

        EcouteurChatPublic ecouteurChatPublic = new EcouteurChatPublic(clientChat, panneauChatPublic);
        panneauChatPublic.setEcouteur(ecouteurChatPublic);

        panneauInvitations = new PanneauInvitations();

        panneauxPrives = new HashMap<>();

        connectes = new DefaultListModel<>();

        //Composant affichant la liste des connectés :
        jlConnectes = new JList<>(connectes);
        jlConnectes.setSelectionMode(DefaultListSelectionModel.SINGLE_SELECTION);
        jlConnectes.setBorder(BorderFactory.createTitledBorder("Connectés"));
        jlConnectes.setPreferredSize(new Dimension(150,500));

        //Enregistrement de l'écouteur de souris:
        jlConnectes.addMouseListener(new EcouteurListeConnectes(clientChat,jlConnectes));

        EcouteurInvitations ecouteurInvitations = new EcouteurInvitations(clientChat,panneauInvitations);
        panneauInvitations.setEcouteur(ecouteurInvitations);

        //Le bureau :
        bureau = new JDesktopPane();
        bureau.setBackground(Color.lightGray);

        this.setLayout(new BorderLayout());
        this.add(jlConnectes, BorderLayout.WEST);
        this.add(panneauInvitations, BorderLayout.EAST);
        JSplitPane jsp1 = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,panneauChatPublic,bureau);
        jsp1.setDividerLocation(300);
        this.add(jsp1, BorderLayout.CENTER);
    }

    public Map<String, PanneauChatPrive> getPanneauxPrives() {
        return panneauxPrives;
    }


    public void ajouterMessage(String msg) {
        this.panneauChatPublic.ajouter(msg);
    }
    public void ajouterConnectes(String str) {
        String[] membres = str.split(":");
        for (String s : membres) {
            System.out.println("Ajout connecte : "+s);
            if (!s.equals(clientChat.getAlias())) //On n'affiche pas l'alias de l'utilisateur dans la liste.
                connectes.addElement(s);
        }
    }

    public void ajouterInvitationRecue(String alias) {
        this.panneauInvitations.ajouterInvitationRecue(alias);
    }

    public void retirerInvitationRecue(String alias) {
        this.panneauInvitations.retirerInvitationRecue(alias);
    }

    public void retirerConnecte(String alias) {
        connectes.removeElement(alias);
        panneauInvitations.retirerInvitationRecue(alias);
        this.retirerSalonPrive(alias);
    }

    /**
     *  Créer une fenêtre interne JInternalFrame dans le bureau de titre alias
     *  etcontenant un panneau de chat, permettant de chatter avec alias
     *
     * @param alias
     */
    public void creerFenetreSalonPrive(String alias,PanneauChatPrive panneauChatPrive) {
        JInternalFrame iFrame = new JInternalFrame(alias);
        // Associe l’écouteur au panneau
        panneauChatPrive.setEcouteur(new EcouteurChatPrive(alias, this.clientChat, panneauChatPrive));
        this.retirerInvitationRecue(alias);

        iFrame.setSize(200,200);
        iFrame.setResizable(true);
        iFrame.setVisible(true);

        // Positionne la fenêtre avec un léger décalage
        iFrame.setLocation(30 + decalageFenetre, 30 + decalageFenetre);
        decalageFenetre += 30; // Décale la prochaine fenêtre pour ne pas superposer


        // Ajoute le panneau à la fenêtre
        iFrame.add(panneauChatPrive);

        // Ajoute la fenêtre au bureau
        bureau.add(iFrame);

        try {
            iFrame.setSelected(true); // met la fenêtre en avant
        } catch (java.beans.PropertyVetoException e) {
            e.printStackTrace();
        }

        // Stocke la référence de la fenêtre si tu veux gérer les fenêtres existantes
        panneauxPrives.put(alias, panneauChatPrive);
    }

    public void afficherFenetreExistante(String alias) {
        for (JInternalFrame frame : bureau.getAllFrames()) {
            if (frame.getTitle().equals(alias)) {
                try {
                    frame.setIcon(false); // déminimise si besoin
                    frame.setSelected(true); // met au premier plan
                } catch (java.beans.PropertyVetoException e) {
                    e.printStackTrace();
                }
                break;
            }
        }
    }

    public void ajouterMessagePrive(String alias, String msg) {

        String message = alias+">>"+msg;
        System.out.println("PRIVÉ : "+alias+">>"+msg);
        //à compléter
        // Vérifie si le panneau privé existe
        PanneauChatPrive panneauPrive = panneauxPrives.get(alias);
        if (panneauPrive != null) {
            // Ajoute le message dans le panneau privé existant
            panneauPrive.ajouter(message);

        } else {
            // Crée un nouveau panneau si nécessaire
            PanneauChatPrive nouveauChat = new PanneauChatPrive();
            // Ajouter le message au destinataire
            nouveauChat.ajouter(message);
            panneauxPrives.put(alias, nouveauChat);

            // Creation nouvelle fenetre
            creerFenetreSalonPrive(alias,nouveauChat);

        }
    }

    public void inviteTicTacToe(String alias) {
        PanneauChatPrive pc = panneauxPrives.get(alias);
        if (pc!=null) {
            pc.invitationAJouerRecue();
        }
    }
    public void annuleInviteTicTacToe(String alias) {
        PanneauChatPrive pc = panneauxPrives.get(alias);
        if (pc!=null) {
            pc.invitationAJouerAnnulee();
        }
    }

    /**
     * Vide les éléments d'interface du panneauPrincipal.
     */
    public void vider() {
        this.connectes.clear();
        this.bureau.removeAll();
        this.panneauxPrives.clear();
        this.panneauInvitations.vider();
        this.panneauChatPublic.vider();
    }

    public void retirerSalonPrive(String alias) {
        this.panneauxPrives.remove(alias);
        JInternalFrame[] fens = bureau.getAllFrames();
        for (JInternalFrame fen:fens) {
            if (fen.getTitle().equals(alias)) {
                fen.setVisible(false);
                bureau.remove(fen);
                break;
            }
        }
    }
    public void setFenetreTicTacToe(String alias, FenetreTicTacToe nouvelleFenetre) {
        PanneauChatPrive pcp = panneauxPrives.get(alias);
        if (pcp != null) {
            FenetreTicTacToe ancienneFenetre = pcp.getFenetreJeu();
            if (nouvelleFenetre == null && ancienneFenetre != null) {
                ancienneFenetre.setVisible(false);
                ancienneFenetre.dispose();
            }

            pcp.setFenetreJeu(nouvelleFenetre);
        }
    }

    public FenetreTicTacToe getFenetreTicTacToe() {
        Iterator<PanneauChatPrive> it = panneauxPrives.values().iterator();
        FenetreTicTacToe fen = null;
        while (it.hasNext()) {
            fen = it.next().getFenetreJeu();
            if (fen!=null)
                return fen;
        }
        return null;
    }

    public void fermerTouteFenetreTicTacToeActive() {
        for (PanneauChatPrive pcp : panneauxPrives.values()) {
            FenetreTicTacToe f = pcp.getFenetreJeu();
            if (f != null) {
                f.setVisible(false);
                f.dispose();         // Détruit la fenêtre après le OK
                pcp.setFenetreJeu(null);
            }
        }
    }

}