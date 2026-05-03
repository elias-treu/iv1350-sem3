package se.kth.iv1350.repairelectricbike.integration;

import java.util.ArrayList;
import java.util.List;

import se.kth.iv1350.repairelectricbike.model.dto.BikeDTO;
import se.kth.iv1350.repairelectricbike.model.dto.CustomerDTO;

/** In-memory customer directory with seeded demo data. */
public class CustomerRegistry {
    private List<CustomerData> customers;

    /** Loads a fixed set of sample customers and bikes. */
    public CustomerRegistry() {
        this.customers = new ArrayList<CustomerData>();
        this.customers.add(new CustomerData(
                "Winifred Watsica",
                "Graciela.Lind@example.net",
                "0723213223",
                List.of(new BikeDTO("Leffler, Doyle and Kihn", "Refined Wooden Chair", "56944541"))));

        this.customers.add(new CustomerData(
                "Antonio Schmidt",
                "Shad_Boyle@example.com",
                "0703218321",
                List.of(new BikeDTO("Jenkins, Lesch and Donnelly", "Handcrafted Concrete Gloves", "16784007"))));

        this.customers.add(new CustomerData(
                "Aubrey Rogahn",
                "Breana_Aufderhar21@example.org",
                "0763838232",
                List.of(new BikeDTO("Gleason, Gusikowski and Kulas", "Awesome Steel Towels", "56195262"))));

        this.customers.add(new CustomerData(
                "Margie Wiegand",
                "Sharon.Lindgren@example.org",
                "0703838945",
                List.of(new BikeDTO("Schoen, Hodkiewicz and Jacobi", "Sleek Bronze Tuna", "93357671"))));

        this.customers.add(new CustomerData(
                "Kerry O'Connell",
                "Anya44@example.net",
                "082354321",
                List.of(new BikeDTO("Mayert - Weissnat", "Practical Plastic Bike", "79753076"))));
    }

    /**
     * @param customerPhoneNumber phone string to match
     * @return DTO copy if found, otherwise {@code null}
     */
    public CustomerDTO findCustomer(String customerPhoneNumber) {
        for (CustomerData customer : this.customers) {
            if (customer.phoneNumber.equals(customerPhoneNumber)) {
                return new CustomerDTO(customer.name, customer.email,customer.phoneNumber, customer.bikes);
            }
        }
        return null;
    }

    private class CustomerData {
        private String name;
        private String email;
        private String phoneNumber;
        private List<BikeDTO> bikes;

        public CustomerData(String name, String email, String phoneNumber, List<BikeDTO> bikes) {
            this.name = name;
            this.email = email;
            this.phoneNumber = phoneNumber;
            this.bikes = bikes;
        }
    }
}
