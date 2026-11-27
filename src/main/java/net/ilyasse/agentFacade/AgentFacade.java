package net.ilyasse.agentFacade;

import net.ilyasse.agent.Agent;
import net.ilyasse.conteneur.ConteneurAgents;
import net.ilyasse.transaction.Transaction;

public class AgentFacade {
    private ConteneurAgents container;

    public AgentFacade() {
        this.container = ConteneurAgents.getInstance();
    }

    // Créer un agent
    public void creerAgent(String nom) {
        Agent agent = new Agent(nom);
        container.ajouterAgent(agent);
    }

    // Supprimer un agent
    public void supprimerAgent(String nom) {
        container.supprimerAgent(nom);
    }

    // Rechercher un agent
    public Agent rechercherAgent(String nom) {
        return container.rechercherAgent(nom);
    }

    // Ajouter une transaction à un agent
    public void ajouterTransaction(String nom, Transaction t) {

        Agent agent = container.rechercherAgent(nom);

        if (agent != null) {
            agent.ajouterTransaction(t);
        } else {
            System.out.println("Agent introuvable !");
        }
    }

    // Afficher tous les agents
    public void afficherAgents() {
        container.afficher();
    }
}
