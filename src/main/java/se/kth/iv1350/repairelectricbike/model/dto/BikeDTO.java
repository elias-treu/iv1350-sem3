package se.kth.iv1350.repairelectricbike.model.dto;

/** Customer bike identity for repair orders. */
public class BikeDTO {
    private String brand;
    private String model;
    private String serialNumber;

    /**
     * @param brand manufacturer or label
     * @param model model name
     * @param serialNumber frame or component serial
     */
    public BikeDTO(String brand, String model, String serialNumber) {
        this.brand = brand;
        this.model = model;
        this.serialNumber = serialNumber;    
    }

    /** @return bike brand */
    public String getBrand() {
        return this.brand;
    }

    /** @return model name */
    public String getModel() {
        return this.model;
    }

    /** @return serial number string */
    public String getSerialNumber() {
        return this.serialNumber;
    }
}
