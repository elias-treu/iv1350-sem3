package se.kth.iv1350.repairelectricbike.integration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import se.kth.iv1350.repairelectricbike.model.dto.CustomerDTO;

class CustomerRegistryTest {

    private static final String PHONE_WINFRED = "0723213223";

    private CustomerRegistry registry;

    @BeforeEach
    void setUp() {
        registry = new CustomerRegistry();
    }

    @AfterEach
    void tearDown() {
        registry = null;
    }

    @Test
    void testFindCustomerReturnsNullWhenPhoneNotInRegistry() {
        CustomerDTO actual = registry.findCustomer("0999999999");
        assertNull(actual);
    }

    @Test
    void testFindCustomerReturnsCustomerWhenPhoneMatchesSeededEntry() {
        CustomerDTO actual = registry.findCustomer(PHONE_WINFRED);

        assertEquals(PHONE_WINFRED, actual.getPhoneNumber());
    }
}
