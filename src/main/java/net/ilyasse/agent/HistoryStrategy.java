package net.ilyasse.agent;

import net.ilyasse.transaction.Transaction;
import net.ilyasse.transaction.TypeTransaction;

import java.util.ArrayList;
import java.util.List;

public class HistoryStrategy implements NotificationStrategy{
    private List<Transaction> historique = new ArrayList<>();

    @Override
    public void traiter(String nomAgent, Transaction transaction) {
        historique.add(transaction);
        System.out.println("Transaction ajoutée à l'historique de " + nomAgent);
    }

    public List<Transaction> getHistorique() {
        return historique;
    }
}
