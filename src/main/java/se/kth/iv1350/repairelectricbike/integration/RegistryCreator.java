package se.kth.iv1350.repairelectricbike.integration;

/** Builds in-memory {@link CustomerRegistry} and {@link RepairOrderRegistry} for the app. */
public class RegistryCreator {
    private CustomerRegistry customerRegistry;
    private RepairOrderRegistry repairOrderRegistry;

    /** Creates empty registries (customer registry pre-seeded with demo customers). */
    public RegistryCreator() {
        this.customerRegistry = new CustomerRegistry();
        this.repairOrderRegistry = new RepairOrderRegistry();
    }

    /** @return customer lookup registry */
    public CustomerRegistry getCustomerRegistry() {
        return this.customerRegistry;
    }

    /** @return repair order storage */
    public RepairOrderRegistry getRepairOrderRegistry() {
        return this.repairOrderRegistry;
    }
}
