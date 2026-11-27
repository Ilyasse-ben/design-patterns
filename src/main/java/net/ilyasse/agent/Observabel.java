package net.ilyasse.agent;

import net.ilyasse.transaction.Transaction;

public interface Observabel {
    void souscrire(Observer observer);

    void desinscrire(Observer observer);

    void notifier(Transaction transaction);
}
