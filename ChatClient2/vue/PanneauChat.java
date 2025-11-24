package vue;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 *
 * @author Abdelmoumène Toudeft (Abdelmoumene.Toudeft@etsmtl.ca)
 * @version 1.0
 * @since 2023-11-01
 */
public class PanneauChat extends JPanel {
    protected JTextArea zoneChat;
    protected JTextField champDeSaisie;

    public PanneauChat() {
        //à compléter.
        //  Gérer le panneau par un BorderLayout
        // (Le constructeur de JPanel utilise FlowLayout par défaut)
        this.setLayout(new BorderLayout());

        // Initialisation des attributs (déjà présent, mais je le déplace
        zoneChat = new JTextArea();
        champDeSaisie = new JTextField();

        //  La zone de chat doit être non éditable
        zoneChat.setEditable(false);

        //  Placer la zone de chat (JTextArea) dans un JScrollPane
        // C'est crucial pour que le texte défile si le contenu dépasse la taille
        JScrollPane scrollPane = new JScrollPane(zoneChat);

        //Placer le JScrollPane au CENTRE
        // BorderLayout.CENTER prendra tout l'espace restant
        this.add(scrollPane, BorderLayout.CENTER);

        //  Contenir le champ de saisie (JTextField) au SUD
        this.add(champDeSaisie, BorderLayout.SOUTH);
    }

    public void ajouter(String msg) {
        zoneChat.append("\n"+msg);
    }
    public void setEcouteur(ActionListener ecouteur) {
        //Enregistrer l'écouteur auprès du champ de saisie
        champDeSaisie.addActionListener(ecouteur);
    }

    public void vider() {
        this.zoneChat.setText("");
    }
}