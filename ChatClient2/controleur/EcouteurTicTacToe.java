package controleur;

import com.chat.client.ClientChat;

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
            String cmd = e.getActionCommand();

            int ligne = Integer.parseInt("" + cmd.charAt(0));
            int colonne = Integer.parseInt("" + cmd.charAt(1));

            String coup = "COUP " + symboleJoueur + " " + ligne + " " + colonne;
            clientChat.envoyer(coup);

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public char getSymboleJoueur() {
        return symboleJoueur;
    }

    public void setSymboleJoueur(char symboleJoueur) {
        this.symboleJoueur = symboleJoueur;
    }
}
