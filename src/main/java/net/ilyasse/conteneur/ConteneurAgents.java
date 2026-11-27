package net.ilyasse.conteneur;

import net.ilyasse.agent.Agent;
import net.ilyasse.transaction.Transaction;

import java.util.HashMap;
import java.util.Map;

public class ConteneurAgents {
    // Instance unique
    private static ConteneurAgents instance;

    // Collection des agents
    private Map<String, Agent> agents;

    // Afficheur
    private HDMI afficheur;

    // bloque statique pour créer l'instance
    static {
        instance=new ConteneurAgents();
    }

    // Constructeur privé
    private ConteneurAgents() {
        System.out.println("%%% la connextion au conteneur fait avec sucssus");
        agents = new HashMap<>();
    }

    // Accès à l'instance unique
    public static ConteneurAgents getInstance() {
        return instance;
    }

    // Ajouter un agent
    public void ajouterAgent(Agent agent) {
        agents.put(agent.getNom(), agent);
    }

    // Supprimer un agent
    public void supprimerAgent(String nom) {
        agents.remove(nom);
    }

    // Rechercher un agent
    public Agent rechercherAgent(String nom) {
        return agents.get(nom);
    }

    // Définir un afficheur
    public void setAfficheur(HDMI afficheur) {
        this.afficheur = afficheur;
    }

    // Afficher l'état du conteneur
    public void afficher() {

        StringBuilder contenu = new StringBuilder();

        contenu.append("=== Conteneur des agents ===\n");

        for (Agent agent : agents.values()) {
            contenu.append("\n").append(agent.getNom()).append("\n");

            for (Transaction t : agent.getTransactions()) {
                contenu.append(t).append("\n");
            }
        }

        if (afficheur != null) {
            afficheur.afficher(contenu.toString());
        } else {
            System.out.println(contenu);
        }
    }
}
