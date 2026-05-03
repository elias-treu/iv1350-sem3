package se.kth.iv1350.repairelectricbike.model;

/** Lifecycle flags for a {@link RepairOrder}. */
public enum State {
    /** Just created; awaiting shop processing. */
    NEWLY_CREATED,
    /** Work proposed; waiting customer accept/reject. */
    READY_FOR_APPROVAL,
    /** Customer declined the proposal. */
    REJECTED,
    /** Customer accepted the proposal. */
    ACCEPTED
}
