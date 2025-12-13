package com.chat.tictactoe;

import observer.Observable; //

// debut
public class EtatPartieTicTacToe extends Observable {
    private char[][] etatPlateau = new char[3][3];

    public EtatPartieTicTacToe() {
        etatPlateau = new char[][]{
                {'.','.','.'},
                {'.','.','.'},
                {'.','.','.'}
        };
    }

    public boolean coup(String strCoup) {
        boolean res = false;
        // Format 3 ligne
        String[] parties = strCoup.split(" ");

        if (parties.length == 3) {
            char symbole = parties[0].charAt(0);
            try {
                int x = Integer.parseInt(parties[1]);
                int y = Integer.parseInt(parties[2]);

                // Vérification des bornes (0 à 2)
                if (x >= 0 && x < 3 && y >= 0 && y < 3) {
                    // Mise à jour du plateau
                    etatPlateau[x][y] = symbole;

                    // Notification des observateurs
                    this.notifierObservateurs();

                    res = true;
                }
            } catch (NumberFormatException e) {
                // Erreur de format, le coup est ignoré
            }
        }
        return res;
    }

    @Override
    public String toString() {
        // Code existant conservé tel quel, même s'il semble avoir des boucles pour les échecs
        String s = "";
        for (byte i=0;i<8;i++) {
            s+=(byte)(8-i)+" ";
            for (int j=0;j<8;j++)
                s+=((etatPlateau[i][j]==' ')?".": etatPlateau[i][j])+" ";
            s+="\n";
        }
        s+="  ";
        for (char j='a';j<='h';j++)
            s+=j+" ";
        return s;
    }

    public char[][] getEtatPlateau() {
        return etatPlateau;
    }

    public void setEtatPlateau(char[][] etatPlateau) {
        this.etatPlateau = etatPlateau;
    }
}