package vue;

import javax.swing.*;
import java.awt.*;

/**
 *
 * @author Abdelmoumène Toudeft (Abdelmoumene.Toudeft@etsmtl.ca)
 * @version 1.0
 * @since 2023-11-01
 */
public class PanneauConfigServeur extends JPanel {
    private JTextField txtAdrServeur, txtNumPort;

    public PanneauConfigServeur(String adr, int port) {
        //à compléter

        this.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.insets = new Insets(5, 5, 5, 5); // Marge interne

        // Initialisation des champs de texte avec les valeurs initiales
        txtAdrServeur = new JTextField(adr, 15);
        // Conversion de l'entier 'port' en String pour le champ de texte
        txtNumPort = new JTextField(String.valueOf(port), 15);

        // Initialisation des Labels (locaux)
        JLabel lblAdresse = new JLabel("Adresse IP :");
        JLabel lblPort = new JLabel("Port :");

        // Ajout des composants au panneau

        // --- Ligne 0 : Adresse ---
        gridBagConstraints.gridx = 0; gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = GridBagConstraints.EAST; // Aligner le label à droite
        this.add(lblAdresse, gridBagConstraints);

        gridBagConstraints.gridx = 1; gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = GridBagConstraints.WEST;
        gridBagConstraints.fill = GridBagConstraints.HORIZONTAL; // Étirer le champ de texte
        this.add(txtAdrServeur, gridBagConstraints);

        // --- Ligne 1 : Port ---
        gridBagConstraints.gridx = 0; gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = GridBagConstraints.EAST;
        gridBagConstraints.fill = GridBagConstraints.NONE;
        this.add(lblPort, gridBagConstraints);

        gridBagConstraints.gridx = 1; gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = GridBagConstraints.WEST;
        gridBagConstraints.fill = GridBagConstraints.HORIZONTAL;
        this.add(txtNumPort, gridBagConstraints);



    }
    public String getAdresseServeur() {
        return txtAdrServeur.getText();
    }
    public String getPortServeur() {
        return txtNumPort.getText();
    }
}
