package vue;

import javax.swing.*;
import java.awt.*; // Nécessaire pour BorderLayout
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
        // Question 2.1
        this.setLayout(new BorderLayout());

        // zone de chat
        zoneChat = new JTextArea();
        zoneChat.setEditable(false); // bloquer

        // JScrollPane au CENTRE
        JScrollPane scrollPane = new JScrollPane(zoneChat);
        this.add(scrollPane, BorderLayout.CENTER);

        //  le champ de saisie au SUD
        champDeSaisie = new JTextField();
        this.add(champDeSaisie, BorderLayout.SOUTH);
    }

    public void ajouter(String msg) {
        zoneChat.append("\n"+msg);
    }

    public void setEcouteur(ActionListener ecouteur) {
        //écouteur auprès du champ de saisie
        champDeSaisie.addActionListener(ecouteur);
    }

    public void vider() {
        this.zoneChat.setText("");
    }
}