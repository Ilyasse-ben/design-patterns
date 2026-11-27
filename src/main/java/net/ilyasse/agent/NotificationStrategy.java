package net.ilyasse.agent;

import net.ilyasse.transaction.Transaction;

public interface NotificationStrategy {
    void traiter(String nomAgent, Transaction transaction);
}
