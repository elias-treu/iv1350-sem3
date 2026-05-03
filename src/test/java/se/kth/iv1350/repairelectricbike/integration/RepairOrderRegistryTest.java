package se.kth.iv1350.repairelectricbike.integration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import se.kth.iv1350.repairelectricbike.model.RepairOrder;
import se.kth.iv1350.repairelectricbike.model.State;
import se.kth.iv1350.repairelectricbike.model.dto.BikeDTO;
import se.kth.iv1350.repairelectricbike.model.dto.CustomerDTO;
import se.kth.iv1350.repairelectricbike.model.dto.RepairOrderDTO;

class RepairOrderRegistryTest {

    private RepairOrderRegistry registry;
    private RepairOrderDTO orderTemplate;
    private CustomerDTO customer;
    private BikeDTO bike;

    @BeforeEach
    void setUp() {
        registry = new RepairOrderRegistry();
        bike = new BikeDTO("BrandX", "ModelY", "SERIAL");
        customer = new CustomerDTO("test Tester", "test@example.se", "0731234567", List.of(bike));
        Date now = new Date();
        orderTemplate = new RepairOrderDTO("Flat tire", now, now, customer, bike);
    }

    @AfterEach
    void tearDown() {
        registry = null;
        orderTemplate = null;
        customer = null;
        bike = null;
    }

    @Test
    void testGetActiveRepairOrdersReturnsEmptyWhenNoOrdersExist() {
        List<RepairOrderDTO> actual = registry.getActiveRepairOrders();
        assertTrue(actual.isEmpty());
    }

    @Test
    void testCreateRepairOrderAddsNewlyCreatedOrderToActiveList() {
        registry.createRepairOrder(orderTemplate);

        int actualSize = registry.getActiveRepairOrders().size();

        assertEquals(1, actualSize);
    }

    @Test
    void testCreateRepairOrderAssignsIdOneToFirstOrder() {
        registry.createRepairOrder(orderTemplate);
        registry.createRepairOrder(orderTemplate);

        int actualFirstId = registry.getRepairOrder(1).toDTO().getId();
        assertEquals(1, actualFirstId);
    }

    @Test
    void testCreateRepairOrderAssignsIdTwoToSecondOrder() {
        registry.createRepairOrder(orderTemplate);
        registry.createRepairOrder(orderTemplate);

        int actualSecondId = registry.getRepairOrder(2).toDTO().getId();
        assertEquals(2, actualSecondId);
    }

    @Test
    void testFindRepairOrderReturnsNullWhenPhoneNotFound() {
        registry.createRepairOrder(orderTemplate);

        RepairOrder actual = registry.findRepairOrder("0000000000");

        assertNull(actual);
    }

    @Test
    void testFindRepairOrderReturnsOrderWhenPhoneMatches() {
        registry.createRepairOrder(orderTemplate);

        RepairOrder actual = registry.findRepairOrder(customer.getPhoneNumber());

        assertEquals(customer.getPhoneNumber(), actual.toDTO().getCustomer().getPhoneNumber());
    }

    @Test
    void testGetRepairOrderThrowsWhenIdMissing() {
        assertThrows(NullPointerException.class, () -> registry.getRepairOrder(99));
    }

    @Test
    void testGetActiveRepairOrdersOmitsOrdersNotInNewlyCreatedState() {
        registry.createRepairOrder(orderTemplate);
        RepairOrder loaded = registry.getRepairOrder(1);
        loaded.finalizeRepairOrder();
        registry.updateRepairOrder(loaded);

        List<RepairOrderDTO> active = registry.getActiveRepairOrders();

        assertTrue(active.isEmpty());
    }

    @Test
    void testUpdateRepairOrderPersistsAcceptedState() {
        registry.createRepairOrder(orderTemplate);
        RepairOrder loaded = registry.getRepairOrder(1);
        loaded.acceptRepairOrder();
        registry.updateRepairOrder(loaded);

        State actual = registry.getRepairOrder(1).toDTO().getState();

        assertEquals(State.ACCEPTED, actual);
    }
}
