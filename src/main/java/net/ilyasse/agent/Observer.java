package net.ilyasse.agent;

import net.ilyasse.transaction.Transaction;

public interface Observer {
    void update(String namAgent, Transaction transaction);
}
