package se.kth.iv1350.repairelectricbike.integration;

import se.kth.iv1350.repairelectricbike.model.Receipt;

/** Sends formatted receipt text to standard output. */
public class Printer {
    /** Default printer (no configuration). */
    public Printer() {

    }

    /** Prints the receipt built from {@code receipt}. */
    public void printRepairOrder(Receipt receipt) {
        System.out.println(receipt.createReceipt());
    }
}
