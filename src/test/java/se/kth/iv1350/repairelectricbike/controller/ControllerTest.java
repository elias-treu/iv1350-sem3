package se.kth.iv1350.repairelectricbike.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Date;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import se.kth.iv1350.repairelectricbike.integration.RegistryCreator;
import se.kth.iv1350.repairelectricbike.model.State;
import se.kth.iv1350.repairelectricbike.model.dto.BikeDTO;
import se.kth.iv1350.repairelectricbike.model.dto.CustomerDTO;
import se.kth.iv1350.repairelectricbike.model.dto.RepairOrderDTO;

class ControllerTest {

    private static final String PHONE_NUMBER = "0723213223";

    private RegistryCreator registryCreator;
    private Controller controller;
    private PrintStream originalSystemOut;

    @BeforeEach
    void setUp() {
        registryCreator = new RegistryCreator();
        controller = new Controller(registryCreator);
        originalSystemOut = System.out;
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalSystemOut);
        registryCreator = null;
        controller = null;
        originalSystemOut = null;
    }

    @Test
    void testFindCustomerReturnsNullWhenPhoneUnknown() {
        CustomerDTO actual = controller.findCustomer("0101010101");
        assertNull(actual);
    }

    @Test
    void testFindCustomerReturnsSeededCustomerWhenPhoneMatches() {
        CustomerDTO actual = controller.findCustomer(PHONE_NUMBER);

        assertEquals(PHONE_NUMBER, actual.getPhoneNumber());
    }

    @Test
    void testCreateRepairOrderAddsExactlyOneActiveOrder() {
        CustomerDTO customer = controller.findCustomer(PHONE_NUMBER);
        BikeDTO bike = customer.getBikes().get(0);

        controller.createRepairOrder("a", new Date(), customer, bike);

        int actualCount = controller.getActiveRepairOrders().size();
        assertEquals(1, actualCount);
    }

    @Test
    void testGetRepairOrderReturnsNewlyCreatedStateAfterCreate() {
        CustomerDTO customer = controller.findCustomer(PHONE_NUMBER);
        BikeDTO bike = customer.getBikes().get(0);
        controller.createRepairOrder("b", new Date(), customer, bike);

        RepairOrderDTO actual = controller.getRepairOrder(1);

        assertEquals(State.NEWLY_CREATED, actual.getState());
    }

    @Test
    void testRejectRepairOrderSetsStateToRejected() {
        CustomerDTO customer = controller.findCustomer(PHONE_NUMBER);
        BikeDTO bike = customer.getBikes().get(0);
        controller.createRepairOrder("c", new Date(), customer, bike);
        controller.getRepairOrder(1);

        controller.rejectRepairOrder();

        RepairOrderDTO actual = controller.getRepairOrder(1);
        assertEquals(State.REJECTED, actual.getState());
    }

    @Test
    void testAcceptRepairOrderSetsStateToAccepted() {
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        System.setOut(new PrintStream(captured));
        CustomerDTO customer = controller.findCustomer(PHONE_NUMBER);
        BikeDTO bike = customer.getBikes().get(0);
        controller.createRepairOrder("d", new Date(), customer, bike);
        controller.getRepairOrder(1);

        controller.acceptRepairOrder();

        RepairOrderDTO actual = controller.getRepairOrder(1);
        assertEquals(State.ACCEPTED, actual.getState());
    }

    @Test
    void testAcceptRepairOrderSendsNonEmptyOutputToStandardOut() {
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        System.setOut(new PrintStream(captured));
        CustomerDTO customer = controller.findCustomer(PHONE_NUMBER);
        BikeDTO bike = customer.getBikes().get(0);
        controller.createRepairOrder("e", new Date(), customer, bike);
        controller.getRepairOrder(1);

        controller.acceptRepairOrder();

        assertTrue(captured.toString().length() > 0);
    }

    @Test
    void testFindRepairOrderThrowsWhenNoMatchingOrderExists() {
        assertThrows(NullPointerException.class, () -> controller.findRepairOrder("0731234567"));
    }
}
