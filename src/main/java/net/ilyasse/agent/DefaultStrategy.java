package net.ilyasse.agent;

import net.ilyasse.transaction.Transaction;

public class DefaultStrategy implements NotificationStrategy{
    @Override
    public void traiter(String nomAgent, Transaction transaction) {
        System.out.println("Notification reçue de " + nomAgent);
        System.out.println("Transaction : " + transaction);
    }
}
