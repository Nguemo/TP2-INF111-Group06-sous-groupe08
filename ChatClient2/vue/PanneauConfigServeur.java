package vue;

import javax.swing.*;

/**
 *
 * @author Abdelmoumène Toudeft (Abdelmoumene.Toudeft@etsmtl.ca)
 * @version 1.0
 * @since 2023-11-01
 */
public class PanneauConfigServeur extends JPanel {
    private JTextField txtAdrServeur, txtNumPort;

    public PanneauConfigServeur(String adr, int port) {
        // alignement  des les champs
        this.setLayout(new java.awt.GridLayout(2, 2, 5, 5));

        // Création des étiquettes
        JLabel lblAdr = new JLabel("Adresse IP:");
        JLabel lblPort = new JLabel("Port:");

        // Initialisation des champs
        txtAdrServeur = new JTextField(adr);
        txtNumPort = new JTextField(String.valueOf(port));

        // Ajout des composants dans l'ordre
        this.add(lblAdr);
        this.add(txtAdrServeur);
        this.add(lblPort);
        this.add(txtNumPort);
    }
    public String getAdresseServeur() {
        return txtAdrServeur.getText();
    }
    public String getPortServeur() {
        return txtNumPort.getText();
    }
}
