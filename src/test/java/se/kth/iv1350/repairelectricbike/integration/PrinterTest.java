package se.kth.iv1350.repairelectricbike.integration;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import se.kth.iv1350.repairelectricbike.model.Receipt;
import se.kth.iv1350.repairelectricbike.model.RepairOrder;
import se.kth.iv1350.repairelectricbike.model.State;
import se.kth.iv1350.repairelectricbike.model.dto.BikeDTO;
import se.kth.iv1350.repairelectricbike.model.dto.CustomerDTO;

class PrinterTest {

    private Printer printer;
    private PrintStream originalSystemOut;
    private Receipt receipt;

    @BeforeEach
    void setUp() {
        printer = new Printer();
        originalSystemOut = System.out;
        BikeDTO bike = new BikeDTO("P", "Q", "Z");
        CustomerDTO customer = new CustomerDTO("Printer User", "pu@example.se", "0751111111", List.of(bike));
        RepairOrder order = new RepairOrder(1, "Noise", new Date(), customer, bike, State.NEWLY_CREATED);
        receipt = new Receipt(order);
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalSystemOut);
        printer = null;
        receipt = null;
        originalSystemOut = null;
    }

    @Test
    void testPrintRepairOrderWritesReceiptTextToStandardOutput() {
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        System.setOut(new PrintStream(captured));
        String expectedFragment = "Printer User";

        printer.printRepairOrder(receipt);

        String actual = captured.toString();
        assertTrue(actual.contains(expectedFragment));
    }
}
