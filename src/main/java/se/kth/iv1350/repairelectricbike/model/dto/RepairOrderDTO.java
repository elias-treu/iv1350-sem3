package se.kth.iv1350.repairelectricbike.model.dto;

import java.util.Date;
import java.util.List;

import se.kth.iv1350.repairelectricbike.model.State;

/** Data transfer object for repair order information crossing layer boundaries. */
public class RepairOrderDTO {
    private String problemDescription;
    private Date date;
    private Date estimatedCompletionDate;
    private CustomerDTO customer;
    private BikeDTO bike;
    private int id;
    private State state;
    private String report;
    private List<RepairTaskDTO> repairTasks;

    /**
     * New order without registry id or lifecycle fields.
     *
     * @param problemDescription customer description of the problem
     * @param date registration date
     * @param estimatedCompletionDate target completion
     * @param customer owning customer
     * @param bike bike under repair
     */
    public RepairOrderDTO(String problemDescription,Date date, Date estimatedCompletionDate, CustomerDTO customer, BikeDTO bike) {
        this.problemDescription = problemDescription;
        this.date = date;
        this.estimatedCompletionDate = estimatedCompletionDate;
        this.customer = customer;
        this.bike = bike;
    }

    /**
     * Order with id and state; diagnostic fields may be uninitialized.
     *
     * @param problemDescription customer description of the problem
     * @param date registration date
     * @param estimatedCompletionDate target completion
     * @param customer owning customer
     * @param bike bike under repair
     * @param id registry id
     * @param state workflow state
     */
    public RepairOrderDTO(String problemDescription,Date date, Date estimatedCompletionDate, CustomerDTO customer, BikeDTO bike, int id, State state) {
        this.problemDescription = problemDescription;
        this.date = date;
        this.estimatedCompletionDate = estimatedCompletionDate;
        this.customer = customer;
        this.bike = bike;
        this.id = id;
        this.state = state;
        this.report = null;
        this.repairTasks = null;
    }

    /**
     * Full snapshot including diagnostics and tasks.
     *
     * @param problemDescription customer description of the problem
     * @param date registration date
     * @param estimatedCompletionDate target completion
     * @param customer owning customer
     * @param bike bike under repair
     * @param id registry id
     * @param state workflow state
     * @param report diagnostic report text
     * @param repairTasks proposed or tracked tasks
     */
    public RepairOrderDTO(String problemDescription,Date date, Date estimatedCompletionDate, CustomerDTO customer, BikeDTO bike, int id, State state, String report, List<RepairTaskDTO> repairTasks) {
        this.problemDescription = problemDescription;
        this.date = date;
        this.estimatedCompletionDate = estimatedCompletionDate;
        this.customer = customer;
        this.bike = bike;
        this.id = id;
        this.state = state;
        this.report = report;
        this.repairTasks = repairTasks;
    }

    /** @return date the order was registered */
    public Date getDate() {
        return date;
    }

    /** @return registry id */
    public int getId() {
        return id;
    }

    /** @return current workflow state */
    public State getState() {
        return state;
    }

    /** @return customer's problem description */
    public String getProblemDescription() {
        return problemDescription;
    }

    /** @return estimated completion date */
    public Date getEstimatedCompletionDate() {
        return estimatedCompletionDate;
    }

    /** @return owning customer */
    public CustomerDTO getCustomer() {
        return customer;
    }

    /** @return bike associated with the order */
    public BikeDTO getBike() {
        return bike;
    }

    /** @return diagnostic report text, if set */
    public String getReport() {
        return report;
    }

    /** @return repair tasks associated with the order */
    public List<RepairTaskDTO> getRepairTasks() {
        return repairTasks;
    }
}
