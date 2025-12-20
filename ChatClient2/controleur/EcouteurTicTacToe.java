package controleur;

import com.chat.client.ClientChat;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EcouteurTicTacToe implements ActionListener {

    private ClientChat clientChat;
    private char symboleJoueur; // Symbole du joueur (X ou O)

    public EcouteurTicTacToe(ClientChat clientChat, char symboleJoueur) {
        this.clientChat = clientChat;
        this.symboleJoueur = symboleJoueur;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            // On récupère le bouton cliqué
            Object source = e.getSource();
            if (!(source instanceof JButton)) return;

            JButton bouton = (JButton) source;
            String cmd = bouton.getActionCommand();

            if (cmd != null && cmd.length() == 2) {
                int ligne = Character.getNumericValue(cmd.charAt(0));
                int colonne = Character.getNumericValue(cmd.charAt(1));
                String messageCoup = "COUP " + symboleJoueur + " " + ligne + " " + colonne;

                clientChat.envoyer(messageCoup + "\n");

                bouton.setEnabled(false);
            }

        } catch (Exception ex) {
            System.err.println("Erreur lors de l'envoi du coup : " + ex.getMessage());
        }
    }

    public char getSymboleJoueur() {
        return symboleJoueur;
    }

    public void setSymboleJoueur(char symboleJoueur) {
        this.symboleJoueur = symboleJoueur;
    }
}
