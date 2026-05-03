package se.kth.iv1350.repairelectricbike.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import se.kth.iv1350.repairelectricbike.model.dto.BikeDTO;
import se.kth.iv1350.repairelectricbike.model.dto.CustomerDTO;
import se.kth.iv1350.repairelectricbike.model.dto.RepairOrderDTO;
import se.kth.iv1350.repairelectricbike.model.dto.RepairTaskDTO;

/** Domain aggregate for one bike repair job and its lifecycle. */
public class RepairOrder {
    private int id;
    private Date date;
    private String problemDescription;
    private Date estimatedCompletionDate;
    private CustomerDTO customer;
    private BikeDTO bike;
    private State state;
    private String report;
    private List<RepairTaskDTO> repairTasks;

    /**
     * Rebuilds an order from data kept in the integration layer (same fields as {@link #toDTO()}).
     *
     * @param dto persisted repair order data
     */
    public RepairOrder(RepairOrderDTO dto) {
        this.id = dto.getId();
        this.date = dto.getDate() != null ? new Date(dto.getDate().getTime()) : new Date();
        this.problemDescription = dto.getProblemDescription();
        this.estimatedCompletionDate = dto.getEstimatedCompletionDate();
        this.customer = dto.getCustomer();
        this.bike = dto.getBike();
        this.state = dto.getState();
        this.report = dto.getReport();
        if (dto.getRepairTasks() != null) {
            this.repairTasks = new ArrayList<>(dto.getRepairTasks());
        } else {
            this.repairTasks = null;
        }
    }

    /**
     * @param id registry id
     * @param problemDescription reported problem
     * @param estimatedCompletionDate shop estimate
     * @param customer customer snapshot
     * @param bike bike snapshot
     * @param state current workflow state
     */
    public RepairOrder(int id, String problemDescription, Date estimatedCompletionDate, CustomerDTO customer, BikeDTO bike,State state) {
        this.id = id;
        this.date = new Date();
        this.problemDescription=problemDescription;
        this.estimatedCompletionDate = estimatedCompletionDate;
        this.customer = customer;
        this.bike = bike;
        this.state = state;
    }

    /** @return DTO mirroring current fields */
    public RepairOrderDTO toDTO() {
        return new RepairOrderDTO(this.problemDescription, this.date, this.estimatedCompletionDate, this.customer, this.bike,this.id,this.state, this.report, this.repairTasks);
    }

    /** Records diagnostics output and proposed tasks. */
    public void addDiagnosticsResults(String report, List<RepairTaskDTO> repairTasks) {
        this.report = report;
        this.repairTasks = repairTasks;
    }

    /** Sets state to {@link State#ACCEPTED}. */
    public void acceptRepairOrder() {
        this.state = State.ACCEPTED;
    }

    /** Sets state to {@link State#REJECTED}. */
    public void rejectRepairOrder() {
        this.state = State.REJECTED;
    }

    /**
     * Marks the task with the same name as {@code task} as completed.
     *
     * @param task task descriptor (name used for match)
     */
    public void completeRepairTask(RepairTaskDTO task) {
        for (int i = 0; i < this.repairTasks.size(); i++) {
            if (this.repairTasks.get(i).getName().equals(task.getName())) {
                RepairTaskDTO updatedTask = new RepairTaskDTO(task.getName(), task.getDescription(), task.getCost(), true);
                this.repairTasks.set(i, updatedTask);
                break;
            }
        }
    }

    /** Sets state to {@link State#READY_FOR_APPROVAL}. */
    public void finalizeRepairOrder() {
        this.state = State.READY_FOR_APPROVAL;
    }
    
}
