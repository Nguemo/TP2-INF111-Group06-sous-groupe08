package controleur;

import com.chat.client.ClientChat;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EcouteurTicTacToe implements ActionListener {

    private ClientChat clientChat;
    private String monSymbole; // On remet le symbole

    // Constructeur AVEC symbole
    public EcouteurTicTacToe(ClientChat clientChat, String monSymbole) {
        this.clientChat = clientChat;
        this.monSymbole = monSymbole;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String action = e.getActionCommand(); // ex: "01"

        if (action != null && action.length() == 2) {
            char ligne = action.charAt(0);
            char colonne = action.charAt(1);

            // On envoie le symbole nettoyé
            // Format : COUP X 0 1
            String commande = "COUP " + monSymbole + " " + ligne + " " + colonne;
            System.out.println("Envoi au serveur : " + commande);
            clientChat.envoyer(commande);
        }
    }
}