package com.chat.tictactoe;

import observer.Observable;

public class EtatPartieTicTacToe extends Observable {
    private char[][] etatPlateau = new char[3][3];

    public EtatPartieTicTacToe() {
        etatPlateau = new char[][]{
                {'.', '.', '.'},
                {'.', '.', '.'},
                {'.', '.', '.'}
        };
    }

    /**
     * Traite un coup reçu du serveur.
     * Format : "X 2 1" (symbole ligne colonne)
     * @param strCoup coup à jouer
     * @return true si le coup est valide et joué, false sinon
     */
    public boolean coup(String strCoup) {
        try {
            String[] parts = strCoup.split(" ");
            if (parts.length != 3) return false;

            char symbole = parts[0].toUpperCase().charAt(0);
            int ligne = Integer.parseInt(parts[1]);
            int colonne = Integer.parseInt(parts[2]);

            if (ligne < 0 || ligne > 2 || colonne < 0 || colonne > 2) {
                return false;
            }

            if (etatPlateau[ligne][colonne] != '.' && etatPlateau[ligne][colonne] != ' ') {
                return false;
            }

            etatPlateau[ligne][colonne] = symbole;

            notifierObservateurs();

            return true;

        } catch (NumberFormatException | NullPointerException e) {
            return false;
        }
    }

    public char[][] getEtatPlateau() {
        return etatPlateau;
    }

    public void setEtatPlateau(char[][] etatPlateau) {
        this.etatPlateau = etatPlateau;
        notifierObservateurs();
    }

    @Override
    public String toString() {
        String s = "";
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++)
                s += (etatPlateau[i][j] == '.' ? "." : etatPlateau[i][j]) + " ";
            s += "\n";
        }
        return s;
    }
}
