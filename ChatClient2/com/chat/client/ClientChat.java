package com.chat.client;

import com.chat.tictactoe.EtatPartieTicTacToe;

/**
 * Cette classe étend la classe Client pour lui ajouter des fonctionnalités
 * spécifiques au chat et au jeu d'échecs en réseau.
 *
 * @author Abdelmoumène Toudeft (Abdelmoumene.Toudeft@etsmtl.ca)
 * @version 1.0
 * @since 2023-09-01
 */
public class ClientChat extends Client {
    //Cette classe est pour le moment vide et sera compléter dans le TP.
    private EtatPartieTicTacToe etatPartieTicTacToe;
    private String alias;
    // Ces parametres premettent de gerer la synchronisation pour plusieurs acceptations
    private final Object lockJoin = new Object();
    private boolean joinOkRecu = false;

    public EtatPartieTicTacToe getEtatPartieEchecs() {
        return etatPartieTicTacToe;
    }
    public void nouvellePartie() {
            this.etatPartieTicTacToe = new EtatPartieTicTacToe();
    }
    public void setEtatPartieEchecs(EtatPartieTicTacToe etatPartieEchecs) {
        this.etatPartieTicTacToe = etatPartieTicTacToe;
    }
    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public void envoyerJoinEtAttendre(String alias) {
        synchronized (lockJoin) {
            joinOkRecu = false;
            envoyer("JOIN " + alias+"\n");

            while (!joinOkRecu) {
                try {
                    lockJoin.wait();
                    if (!joinOkRecu) break; // Sortie de secours si le serveur ne répond pas
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }


    public void envoyerDeclineEtAttendre(String alias) {
        synchronized (lockJoin) {
            joinOkRecu = false;
            envoyer("DECLINE " + alias + "\n");

            while (!joinOkRecu) {
                try {
                    // pour éviter que le thread ne reste bloqué à vie si le serveur crash
                    lockJoin.wait(100);
                    if (!joinOkRecu) break; // Sortie de secours si le serveur ne répond pas
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    // appelée quand le serveur envoie JOINOK et DECLINE
    public void notifierJoinTermine() {
        synchronized (lockJoin) {
            joinOkRecu = true;
            lockJoin.notify();
        }
    }


    public void notifierDeclineTermine() {
        synchronized (lockJoin) {
            joinOkRecu = true;
            lockJoin.notify();
        }
    }
}
