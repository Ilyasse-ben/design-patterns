package net.ilyasse.agent;

import net.ilyasse.transaction.Transaction;

import java.util.ArrayList;
import java.util.List;

public class Agent implements Observabel, Observer{
    private String nom;
    private List<Transaction> transactions;
    private List<Observer> observateurs;
    private NotificationStrategy strategie;

    public Agent(String nom) {
        this.nom = nom;
        this.transactions = new ArrayList<>();
        this.observateurs = new ArrayList<>();
        this.strategie = new DefaultStrategy();
    }

    // Souscription
    @Override
    public void souscrire(Observer observer) {
        if (!observateurs.contains(observer) && observer!=this) {
            observateurs.add(observer);
        }
    }

    // Désinscription
    @Override
    public void desinscrire(Observer observer) {
        observateurs.remove(observer);
    }

    // Notification des observateurs
    @Override
    public void notifier(Transaction transaction) {
        for (Observer observer : observateurs) {
            observer.update(this.nom, transaction);
        }
    }

    // Ajouter une transaction
    public void ajouterTransaction(Transaction transaction) {
        transactions.add(transaction);
        notifier(transaction);
    }

    // Recevoir une notification
    @Override
    public void update(String nomAgent, Transaction transaction) {
        strategie.traiter(nomAgent, transaction);
    }

    // Changer de stratégie
    public void setStrategie(NotificationStrategy strategie) {
        this.strategie = strategie;
    }

    // Afficher les informations de l'agent
    public void afficher() {
        System.out.println("Agent : " + nom);
        System.out.println("Transactions :");

        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }

    // Retourner la transaction ayant le montant maximal
    public Transaction transactionMax() {
        if (transactions.isEmpty()) {
            return null;
        }

        Transaction max = transactions.get(0);

        for (Transaction t : transactions) {
            if (t.getMontant() > max.getMontant()) {
                max = t;
            }
        }

        return max;
    }

    public String getNom() {
        return nom;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }
}
