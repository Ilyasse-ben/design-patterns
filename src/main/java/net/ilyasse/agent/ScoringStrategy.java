package net.ilyasse.agent;

import net.ilyasse.transaction.Transaction;
import net.ilyasse.transaction.TypeTransaction;

public class ScoringStrategy implements NotificationStrategy{
    private double solde = 0;

    @Override
    public void traiter(String nomAgent, Transaction transaction) {

        if (transaction.getType() == TypeTransaction.VENTE) {
            solde += transaction.getMontant();
        } else {
            solde -= transaction.getMontant();
        }

        System.out.println("Solde actuel : " + solde);
    }

    public double getSolde() {
        return solde;
    }
}
