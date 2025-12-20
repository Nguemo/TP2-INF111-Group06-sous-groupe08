package vue;

import com.chat.tictactoe.EtatPartieTicTacToe;
import observer.Observable;
import observer.Observateur;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class PanneauTicTacToe extends JPanel implements Observateur {
    private JButton[][] boutons = new JButton[3][3];
    private EtatPartieTicTacToe partie;
    private ActionListener ecouteurTicTacToe;

    public PanneauTicTacToe(EtatPartieTicTacToe partie) {
        this.partie = partie;
        char[][] etatPlateau = partie.getEtatPlateau();
        this.setLayout(new GridLayout(3,3));

        // Initialisation des boutons
        for (int i = 0; i < boutons.length; i++) {
            for (int j = 0; j < boutons[i].length; j++) {
                boutons[i][j] = new JButton();
                boutons[i][j].setActionCommand(i + "" + j);
                boutons[i][j].setBackground(Color.WHITE);

                if (etatPlateau[i][j] != '.')
                    boutons[i][j].setIcon(ServiceImages.getIconePourSymbole(etatPlateau[i][j]));

                this.add(boutons[i][j]);
            }
        }

        // Connecter l'observateur sur l'observable
        partie.ajouterObservateur(this);
    }

    public void setEcouteurTicTacToe(ActionListener ecouteurTicTacToe) {
        this.ecouteurTicTacToe = ecouteurTicTacToe;
        for (int i = 0; i < boutons.length; i++)
            for (int j = 0; j < boutons[i].length; j++)
                boutons[i][j].addActionListener(ecouteurTicTacToe);
    }

    // Méthode appelée quand l'état du plateau change
    @Override
    public void seMettreAJour(Observable o) {
        SwingUtilities.invokeLater(() -> {
            char[][] etatPlateau = partie.getEtatPlateau();
            for (int i = 0; i < boutons.length; i++) {
                for (int j = 0; j < boutons[i].length; j++) {
                    char symbole = etatPlateau[i][j];
                    if (symbole == '.') {
                        boutons[i][j].setIcon(null);
                        boutons[i][j].setEnabled(true);
                    } else {
                        boutons[i][j].setIcon(ServiceImages.getIconePourSymbole(symbole));
                        boutons[i][j].setEnabled(false);
                    }
                }
            }
            this.repaint();
        });
    }
}
