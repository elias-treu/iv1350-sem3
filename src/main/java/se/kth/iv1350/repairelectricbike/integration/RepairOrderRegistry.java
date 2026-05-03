package se.kth.iv1350.repairelectricbike.integration;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import se.kth.iv1350.repairelectricbike.model.RepairOrder;
import se.kth.iv1350.repairelectricbike.model.State;
import se.kth.iv1350.repairelectricbike.model.dto.RepairOrderDTO;

/** Stores repair orders by id and supports CRUD-style operations used by the controller. */
public class RepairOrderRegistry {
    private int entryCount = 0;
    private HashMap<Integer, RepairOrderDTO> entries = new HashMap<>();

    /** Empty registry; ids start from 1 on first create. */
    public RepairOrderRegistry() {

    }

    /**
     * Assigns a new id and stores the order in {@link State#NEWLY_CREATED}.
     *
     * @param order template without id/state (date and fields from DTO)
     */
    public void createRepairOrder(RepairOrderDTO order) {
        int id = entryCount + 1;
        RepairOrderDTO repairOrder = new RepairOrderDTO(order.getProblemDescription(), order.getDate(),
                order.getEstimatedCompletionDate(), order.getCustomer(), order.getBike(), id, State.NEWLY_CREATED);
        entries.put(id, repairOrder);
        this.entryCount++;

    }

    /**
     * @return orders whose state is {@link State#NEWLY_CREATED}
     */
    public List<RepairOrderDTO> getActiveRepairOrders() {
        List<RepairOrderDTO> activeRepairOrders = new ArrayList<RepairOrderDTO>();
        for (RepairOrderDTO order : entries.values()) {
            if (order.getState() == State.NEWLY_CREATED) {
                activeRepairOrders.add(order);
            }
        }
        return activeRepairOrders;
    }

    /**
     * Reconstructs a domain {@link RepairOrder} from stored DTO data.
     *
     * @param orderId registry key
     * @return domain entity (not a DTO)
     */
    public RepairOrder getRepairOrder(int orderId) {
        RepairOrderDTO order = entries.get(orderId);
        return new RepairOrder(order);
    }

    /**
     * First order whose customer phone matches.
     *
     * @param customerPhoneNumber phone to match
     * @return domain entity, or {@code null} if none
     */
    public RepairOrder findRepairOrder(String customerPhoneNumber) {
        for (RepairOrderDTO order : entries.values()) {
            if (order.getCustomer().getPhoneNumber().equals(customerPhoneNumber)) {
                return new RepairOrder(order);
            }
        }
        return null;
    }

    /** Persists changes from a domain {@link RepairOrder} back into the map. */
    public void updateRepairOrder(RepairOrder order) {
        RepairOrderDTO updatedOrder = order.toDTO();
        entries.replace(updatedOrder.getId(), updatedOrder);
    }
}
