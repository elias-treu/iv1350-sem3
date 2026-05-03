package se.kth.iv1350.repairelectricbike.model;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import se.kth.iv1350.repairelectricbike.model.dto.BikeDTO;
import se.kth.iv1350.repairelectricbike.model.dto.CustomerDTO;

class ReceiptTest {

    private Receipt receipt;
    private RepairOrder order;

    @BeforeEach
    void setUp() {
        BikeDTO bike = new BikeDTO("Crescent", "Elvira", "ABC123");
        CustomerDTO customer = new CustomerDTO("test Receipt", "test@example.se", "0760000000", List.of(bike));
        Date estimate = new Date();
        String problem = "Batteri dött";
        order = new RepairOrder(7, problem, estimate, customer, bike, State.NEWLY_CREATED);
        receipt = new Receipt(order);
    }

    @AfterEach
    void tearDown() {
        receipt = null;
        order = null;
    }

    @Test
    void testCreateReceiptContainsCustomerName() {
        String expectedFragment = "test Receipt";

        String actual = receipt.createReceipt();

        assertTrue(actual.contains(expectedFragment));
    }

    @Test
    void testCreateReceiptContainsProblemDescription() {
        String expectedFragment = "Batteri dött";

        String actual = receipt.createReceipt();

        assertTrue(actual.contains(expectedFragment));
    }
}
