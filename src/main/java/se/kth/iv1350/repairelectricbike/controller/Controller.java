package se.kth.iv1350.repairelectricbike.controller;

import java.util.Date;
import java.util.List;

import se.kth.iv1350.repairelectricbike.integration.CustomerRegistry;
import se.kth.iv1350.repairelectricbike.integration.Printer;
import se.kth.iv1350.repairelectricbike.integration.RegistryCreator;
import se.kth.iv1350.repairelectricbike.integration.RepairOrderRegistry;
import se.kth.iv1350.repairelectricbike.model.Receipt;
import se.kth.iv1350.repairelectricbike.model.RepairOrder;
import se.kth.iv1350.repairelectricbike.model.dto.BikeDTO;
import se.kth.iv1350.repairelectricbike.model.dto.CustomerDTO;
import se.kth.iv1350.repairelectricbike.model.dto.RepairOrderDTO;
import se.kth.iv1350.repairelectricbike.model.dto.RepairTaskDTO;

/** Coordinates bike repair workflows using customer and repair-order registries. */
public class Controller {
    private CustomerRegistry customerRegistry;
    private RepairOrderRegistry repairOrderRegistry;
    private RepairOrder order;
    private Printer printer;

    /**
     * Creates a controller wired to registries from the given creator.
     *
     * @param creator factory providing customer and repair-order registries
     */
    public Controller(RegistryCreator creator) {
        this.customerRegistry = creator.getCustomerRegistry();
        this.repairOrderRegistry = creator.getRepairOrderRegistry();
        this.printer = new Printer();
    }

    /**
     * Looks up a customer by phone number.
     *
     * @param customerPhoneNumber customer phone, as stored in the registry
     * @return matching customer, or {@code null} if none found
     */
    public CustomerDTO findCustomer(String customerPhoneNumber) {
        return this.customerRegistry.findCustomer(customerPhoneNumber);
    }

    /**
     * Registers a new repair order for the given customer and bike.
     *
     * @param problemDescription text describing the issue
     * @param estimatedCompletionDate target completion date
     * @param customer owning customer
     * @param bike bike to repair
     */
    public void createRepairOrder(String problemDescription,Date estimatedCompletionDate, CustomerDTO customer, BikeDTO bike) {
        this.repairOrderRegistry.createRepairOrder(new RepairOrderDTO(problemDescription,new Date(), estimatedCompletionDate, customer, bike));
    }

    /**
     * @return repair orders still in {@link se.kth.iv1350.repairelectricbike.model.State#NEWLY_CREATED} state
     */
    public List<RepairOrderDTO> getActiveRepairOrders() {
       return this.repairOrderRegistry.getActiveRepairOrders();
    }

    /**
     * Loads an order by id and remembers it as the current working order.
     *
     * @param orderId registry id
     * @return DTO for that order
     */
    public RepairOrderDTO getRepairOrder(int orderId) {
        this.order = this.repairOrderRegistry.getRepairOrder(orderId);
        return this.order.toDTO();
    }

    /**
     * Stores diagnostics report and proposed tasks on the current order and persists.
     *
     * @param report diagnostic text
     * @param tasks planned repair tasks
     */
    public void enterDiagnosticsResults(String report, List<RepairTaskDTO> tasks) {
        this.order.addDiagnosticsResults(report, tasks);
        this.repairOrderRegistry.updateRepairOrder(this.order);
    }

    /**
     * Finds a repair order for a customer phone and sets it as the current working order.
     *
     * @param customerPhoneNumber customer phone
     * @return matching order DTO, or {@code null} if none
     */
    public RepairOrderDTO findRepairOrder(String customerPhoneNumber) {
        this.order = this.repairOrderRegistry.findRepairOrder(customerPhoneNumber);
        return this.order.toDTO();
    }

    /**
     * Marks the given task completed on the current order and persists.
     *
     * @param task task to complete (matched by name)
     */
    public void completeRepairTask(RepairTaskDTO task) {
        this.order.completeRepairTask(task);
        this.repairOrderRegistry.updateRepairOrder(this.order);
    }

    /** Moves the current order to ready-for-approval and persists. */
    public void finalizeRepairOrder() {
        this.order.finalizeRepairOrder();
        this.repairOrderRegistry.updateRepairOrder(this.order);
    }

    /** Accepts the current order, prints receipt, and persists. */
    public void acceptRepairOrder() {
        this.order.acceptRepairOrder();
        printRepairOrder();
        this.repairOrderRegistry.updateRepairOrder(this.order);
    }

    /** Rejects the current order and persists. */
    public void rejectRepairOrder() {
        this.order.rejectRepairOrder();
        this.repairOrderRegistry.updateRepairOrder(this.order);
    }

    private void printRepairOrder() {
        Receipt receipt = new Receipt(this.order);
        this.printer.printRepairOrder(receipt);
    }
    
}
