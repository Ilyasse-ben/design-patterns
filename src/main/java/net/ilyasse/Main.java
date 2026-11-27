package net.ilyasse;

import net.ilyasse.transaction.Transaction;
import net.ilyasse.transaction.TypeTransaction;

import java.util.Date;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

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

    }
}