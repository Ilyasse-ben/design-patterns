package net.ilyasse;

import net.ilyasse.agent.Agent;
import net.ilyasse.agent.ScoringStrategy;
import net.ilyasse.agentFacade.AgentFacade;
import net.ilyasse.conteneur.ConteneurAgents;
import net.ilyasse.conteneur.EcranHDMI;
import net.ilyasse.conteneur.EcranVGA;
import net.ilyasse.conteneur.VGAAdapter;
import net.ilyasse.transaction.Transaction;
import net.ilyasse.transaction.TypeTransaction;

import java.util.Date;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        
        //=====================================================//
        //============ Test de la calsse Transaction ==========//
        //=====================================================//

        System.out.println("======================= test de la classe Transaction ============================");

        Transaction t1 = new Transaction.Builder()
                .id("T001")
                .date(new Date())
                .montant(5000)
                .type(TypeTransaction.VENTE)
                .build();

        Transaction t2 = new Transaction.Builder()
                .id("T002")
                .date(new Date())
                .montant(2000)
                .type(TypeTransaction.ACHAT)
                .build();

        System.out.println(t1);
        System.out.println(t2);

        System.out.println("=============================================================================");

        //=====================================================//
        //============ Test de la calsse Agent ==========//
        //=====================================================//

        System.out.println("******************************* Test de la classe Agent ********************************");

        // Création des agents
        Agent ilyasse = new Agent("Ilyasse");
        Agent glsid = new Agent("GLSID");

        // glsid s'abonne à ilyasse

        ilyasse.souscrire(glsid);

        // ilyasse ajoute une transaction
        System.out.println("=== Ajout d'une transaction ===");
        ilyasse.ajouterTransaction(t1);

        // Afficher les transactions d'ilyasse
        System.out.println("\n=== Informations ilyasse ===");
        ilyasse.afficher();

        // Tester la stratégie Scoring
        System.out.println("\n=== Changement de stratégie ===");

        ScoringStrategy scoring = new ScoringStrategy();
        glsid.setStrategie(scoring);


        // ilyasse ajoute une deuxième transaction
        ilyasse.ajouterTransaction(t2);

        System.out.println("Solde de glsid : " + scoring.getSolde());

        // Tester la transaction maximale
        System.out.println("\n=== Transaction maximale ===");
        System.out.println(ilyasse.transactionMax());
        System.out.println("************************************************************************");
        //=====================================================//
        //============ Test de la calsse Conteneur ==========//
        //=====================================================//

        System.out.println("$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$ Teste de la classe conteneur $$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$");

        // Récupération du conteneur unique
        ConteneurAgents container = ConteneurAgents.getInstance();


        // Ajout des agents
        container.ajouterAgent(ilyasse);
        container.ajouterAgent(glsid);


        // Test de recherche
        Agent resultat = container.rechercherAgent("Ilyasse");

        System.out.println("Agent recherché : " + resultat.getNom());

        // Test de l'affichage HDMI
        container.setAfficheur(new EcranHDMI());
        container.afficher();

        // Test de l'affichage VGA avec Adapter
        EcranVGA vga = new EcranVGA();

        container.setAfficheur(new VGAAdapter(vga));
        container.afficher();

        // Test de suppression
        container.supprimerAgent("GLSID");

        System.out.println("\nAprès suppression :");
        container.afficher();

        // Test Singleton
        ConteneurAgents container2 = ConteneurAgents.getInstance();

        System.out.println("\nMême instance ? " + (container == container2));

        System.out.println("$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$");
        //=====================================================//
        //============ Test de la classe AgentFacade ==========//
        //=====================================================//

        System.out.println("%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%% test de la classe AgentFacade %%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%");
        // Création de la façade
        AgentFacade facade = new AgentFacade();

        // Création des agents
        facade.creerAgent("Ahmed");
        facade.creerAgent("Youssef");

        // Création d'une transaction
        Transaction t3 = new Transaction.Builder()
                .id("T003")
                .date(new Date())
                .montant(9000)
                .type(TypeTransaction.VENTE)
                .build();

        // Ajouter la transaction à Ahmed
        facade.ajouterTransaction("Ahmed", t3);

        // Afficher les agents
        facade.afficherAgents();

        // Rechercher un agent
        Agent agent = facade.rechercherAgent("Ahmed");

        if (agent != null) {
            System.out.println("Agent trouvé : " + agent.getNom());
        }

        // Supprimer un agent
        facade.supprimerAgent("Youssef");
        System.out.println("%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%");

    }
}