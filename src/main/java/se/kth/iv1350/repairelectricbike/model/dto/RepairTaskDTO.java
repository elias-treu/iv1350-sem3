package se.kth.iv1350.repairelectricbike.model.dto;

/** One line item of work on a repair order (name, cost, completion flag). */
public class RepairTaskDTO {
    private String name;
    private String description;
    private double cost;
    private boolean completed;

    /**
     * @param name short task title
     * @param description detail text
     * @param cost price for this task
     * @param completed whether work is done
     */
    public RepairTaskDTO(String name, String description, double cost, boolean completed) {
        this.name = name;
        this.description = description;
        this.cost = cost;
        this.completed = completed;
    }

    /** @return task title */
    public String getName() {
        return name;
    }

    /** @return task description */
    public String getDescription() {
        return description;
    }

    /** @return monetary cost */
    public double getCost() {
        return cost;
    }

    /** @return {@code true} if the task is marked completed */
    public boolean isCompleted() {
        return completed;
    }
    
}
