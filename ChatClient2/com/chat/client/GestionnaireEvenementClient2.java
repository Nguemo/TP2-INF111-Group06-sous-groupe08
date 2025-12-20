package com.chat.client;

import com.chat.commun.evenement.Evenement;
import com.chat.commun.evenement.GestionnaireEvenement;
import com.chat.commun.net.Connexion;
import com.chat.tictactoe.EtatPartieTicTacToe;
import com.chat.programme.MainFrame;
import controleur.EcouteurTicTacToe;
import vue.FenetreTicTacToe;
import vue.PanneauChatPrive;
import vue.PanneauPrincipal;
import vue.PanneauTicTacToe;

import javax.swing.*;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class GestionnaireEvenementClient2 implements GestionnaireEvenement {
    private ClientChat client;
    private PanneauPrincipal panneauPrincipal;

    /**
     * Construit un gestionnaire d'événements pour un client.
     *
     * @param client Client Le client pour lequel ce gestionnaire gère des événements
     */
    public GestionnaireEvenementClient2(ClientChat client, PanneauPrincipal panneauPrincipal) {

        this.client = client;
        this.panneauPrincipal = panneauPrincipal;
        this.client.setGestionnaireEvenementClient(this);
    }
    @Override
    public void traiter(Evenement evenement) {
        Object source = evenement.getSource();
        Connexion cnx;
        String typeEvenement, arg, str, alias;
        int i;
        String[] membres, invAlias;
        EtatPartieTicTacToe etat;
        MainFrame fenetre;
        FenetreTicTacToe fenetreTicTacToe = null;



        if (source instanceof Connexion) {
            cnx = (Connexion) source;
            typeEvenement = evenement.getType();
            switch (typeEvenement) {
                /******************* COMMANDES GÉNÉRALES *******************/
                case "END": //Le serveur demande de fermer la connexion
                    client.deconnecter(); //On ferme la connexion
                    panneauPrincipal.setVisible(false);
                    System.out.println("Vider panneau principal");
                    panneauPrincipal.vider();
                    break;
                case "WAIT_FOR": //Le serveur demande de choisir un alias
                    boolean termine = false;
                    while (!termine) {
                        fenetre = (MainFrame)panneauPrincipal.getTopLevelAncestor();
                        alias = JOptionPane.showInputDialog(fenetre,"Votre alias :");
                        if (alias != null) {
                            if (!"".equals(alias.trim())) {
                                client.envoyer(alias);
                                client.setAlias(alias);
                                //Mise à jour de la connexion
                                client.setConnecte(true);
                                //Notification de observateur pour la connexion
                                client.notifierObservateurs();
                                termine = true;
                            }
                        } else {
                            client.deconnecter();
                            termine = true;
                        }
                    }
                    break;
                case "NEW": //Un client s'est connecté
                    alias = evenement.getArgument();
                    panneauPrincipal.ajouterConnectes(alias);
                    break;
                case "EXIT": //Un client s'est déconnecté
                    alias = evenement.getArgument();
                    System.out.println(alias+" a quitté le serveur");
                    panneauPrincipal.retirerConnecte(alias);
                    break;
                case "LIST": //Le serveur a renvoyé la liste des connectés
                    arg = evenement.getArgument();
                    panneauPrincipal.ajouterConnectes(arg.trim());
                    break;
                /******************* CHAT PUBLIC *******************/
                case "HIST": //Le serveur a renvoyé l'historique des messages du chat public
                    panneauPrincipal.setVisible(true);
                    fenetre = (MainFrame)panneauPrincipal.getTopLevelAncestor();
                    fenetre.setTitle(MainFrame.TITRE+" - "+client.getAlias());
                    cnx.envoyer("LIST");
                    arg = evenement.getArgument();
                    panneauPrincipal.ajouterMessage(arg);
                    break;
                case "OK":
                    panneauPrincipal.setVisible(true);
                    fenetre = (MainFrame)panneauPrincipal.getTopLevelAncestor();
                    fenetre.setTitle(MainFrame.TITRE+" - "+client.getAlias());
                    cnx.envoyer("LIST");
                    break;
                case "MSG":
                    panneauPrincipal.ajouterMessage(evenement.getArgument());
                    break;
                /******************* CHAT PRIVÉ *******************/
                case "JOIN":
                    alias = evenement.getArgument();
                    panneauPrincipal.ajouterInvitationRecue(alias);
                    break;

                case "JOINOK":
                   arg = evenement.getArgument();

                    PanneauChatPrive panneau = panneauPrincipal.getPanneauxPrives().get(arg);
                    if (panneau == null) {
                        // Crée le panneau s’il n’existe pas
                        panneau = new PanneauChatPrive();
                        panneauPrincipal.getPanneauxPrives().put(arg, panneau);

                        // Crée une nouvelle fenêtre interne pour ce panneau
                        panneauPrincipal.creerFenetreSalonPrive(arg, panneau);
                        //Attente synchronisation d'acceptation JOINOK
                        client.notifierJoinTermine();

                        System.out.println(arg + " Vous êtes en chat privé avec " + arg +
                                " (PRV alias msg pour lui envoyer un message en privé)");
                    } else {
                        // Si le panneau existe déjà, on peut juste mettre la fenêtre en avant
                        panneauPrincipal.afficherFenetreExistante(arg);
                    }
                    break;

                case "PRV":
                    arg = evenement.getArgument();
                    i = arg.indexOf(' ');
                    if (i == -1) //message vide. Ne devrait pas arriver.
                        break;
                    else {
                        alias = arg.substring(0, i);
                        String msg = arg.substring(i).trim();
                        panneauPrincipal.ajouterMessagePrive(alias,msg);
                    }
                    break;
                case "DECLINE":
                    arg = evenement.getArgument();
                    panneauPrincipal.retirerInvitationRecue(arg);
                    //Attente synchronisation de DECLINE
                    client.notifierDeclineTermine();
                    break;
                case "INV": //Le serveur a renvoyé la liste des invitations reçues
                    arg = evenement.getArgument();
                    invAlias = arg.split(":");
                    System.out.println("\t\tInvitations reçues :");
                    for (String s:invAlias)
                        System.out.println("\t\t\t- "+s);
                    break;
                case "QUIT" :
                    arg = evenement.getArgument();
                    panneauPrincipal.retirerSalonPrive(arg);
                    System.out.println(arg +" a quitté le salon privé.");
                    break;
                /******************* JEU D'ÉCHECS EN RÉSEAU *******************/
                case "TTT":
                    alias = evenement.getArgument();
                    panneauPrincipal.inviteTicTacToe(alias);
                    break;
                case "DECLINE_TTT":
                    alias = evenement.getArgument();
                    panneauPrincipal.annuleInviteTicTacToe(alias);
                    break;
                case "TTTOK":
                    arg = evenement.getArgument();
                    str = arg.substring(arg.indexOf(" ") + 1); // Symbole du joueur
                    arg = arg.substring(0, arg.indexOf(" "));  // Alias de l'adversaire
                    client.nouvellePartie();
                    System.out.println("Partie d'échecs démarrée avec " + arg + ". Votre couleur est : " + str);
                    System.out.println(client.getEtatPartieEchecs());

                    PanneauTicTacToe panneauTicTacToe = new PanneauTicTacToe(client.getEtatPartieEchecs());

                    EcouteurTicTacToe ecouteurTicTacToe = new EcouteurTicTacToe(client, str.charAt(0));
                    panneauTicTacToe.setEcouteurTicTacToe(ecouteurTicTacToe);

                    fenetreTicTacToe = new FenetreTicTacToe(panneauTicTacToe, "Vous (" + str + ") contre " + arg);
                    fenetreTicTacToe.setVisible(true);

                    panneauPrincipal.setFenetreTicTacToe(arg, fenetreTicTacToe);
                    break;

                case "INVALID":
                    System.out.println(evenement.getArgument());
                    fenetreTicTacToe=panneauPrincipal.getFenetreTicTacToe();
                    JOptionPane.showMessageDialog(fenetreTicTacToe,evenement.getArgument());
                    break;
                case "COUP":
                    etat = ((ClientChat)client).getEtatPartieEchecs();
                    arg = evenement.getArgument();
                    if (etat.coup(arg)) {
                        System.out.println(etat);
                    }
                    break;
                case "TTT_END": //partie terminée
                    break;

                case "ABANDON":
                    String messageComplet = evenement.getArgument();

                    String aliasDuMessage = messageComplet.split(" ")[0];

                    ((ClientChat)client).notifierJoinTermine();

                    SwingUtilities.invokeLater(() -> {

                        JOptionPane.showMessageDialog(null, messageComplet);

                        panneauPrincipal.fermerTouteFenetreTicTacToeActive();
                        ((ClientChat)client).setEtatPartieEchecs(null);
                    });
                    break;
                /******************* TRAITEMENT PAR DÉFAUT *******************/
                default:
                    System.out.println("RECU : "+evenement.getType()+" "+evenement.getArgument());
            }
        }
    }
}