package se.kth.iv1350.repairelectricbike.model.dto;

import java.util.List;

/** Customer contact data and registered bikes. */
public class CustomerDTO {
    private String name;
    private String email;
    private String phoneNumber;
    private List<BikeDTO> bikes;

    /**
     * @param name full name
     * @param email contact email
     * @param phoneNumber primary phone (lookup key in demo data)
     * @param bikes bikes owned by this customer
     */
    public CustomerDTO(String name, String email, String phoneNumber, List<BikeDTO> bikes) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.bikes = bikes;
    }

    /** @return customer name */
    public String getName() {
        return this.name;
    }

    /** @return email address */
    public String getEmail() {
        return this.email;
    }

    /** @return phone number */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /** @return list of bikes (may be empty, not null) */
    public List<BikeDTO> getBikes() {
        return this.bikes;
    }
}
