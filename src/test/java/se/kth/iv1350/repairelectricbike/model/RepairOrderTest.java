package se.kth.iv1350.repairelectricbike.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import se.kth.iv1350.repairelectricbike.model.dto.BikeDTO;
import se.kth.iv1350.repairelectricbike.model.dto.CustomerDTO;
import se.kth.iv1350.repairelectricbike.model.dto.RepairTaskDTO;

class RepairOrderTest {

    private RepairOrder order;
    private CustomerDTO customer;
    private BikeDTO bike;
    private Date estimatedCompletionDate;

    @BeforeEach
    void setUp() {
        bike = new BikeDTO("TestBrand", "TestModel", "SN1");
        customer = new CustomerDTO("Test Customer", "c@test.se", "0700000000", List.of(bike));
        estimatedCompletionDate = new Date();
        order = new RepairOrder(42, "Broken wheel", estimatedCompletionDate, customer, bike,
                State.NEWLY_CREATED);
    }

    @AfterEach
    void tearDown() {
        order = null;
        customer = null;
        bike = null;
        estimatedCompletionDate = null;
    }

    @Test
    void testAcceptRepairOrderSetsStateToAccepted() {
        State expectedState = State.ACCEPTED;

        order.acceptRepairOrder();
        State actualState = order.toDTO().getState();

        assertEquals(expectedState, actualState);
    }

    @Test
    void testRejectRepairOrderSetsStateToRejected() {
        State expectedState = State.REJECTED;

        order.rejectRepairOrder();
        State actualState = order.toDTO().getState();

        assertEquals(expectedState, actualState);
    }

    @Test
    void testFinalizeRepairOrderSetsStateToReadyForApproval() {
        State expectedState = State.READY_FOR_APPROVAL;

        order.finalizeRepairOrder();
        State actualState = order.toDTO().getState();

        assertEquals(expectedState, actualState);
    }

    @Test
    void testAddDiagnosticsResultsExposesReportInDto() {
        String expectedReport = "Wheel alignment needed";
        List<RepairTaskDTO> emptyTasks = new ArrayList<>();

        order.addDiagnosticsResults(expectedReport, emptyTasks);
        String actualReport = order.toDTO().getReport();

        assertEquals(expectedReport, actualReport);
    }

    @Test
    void testCompleteRepairTaskMarksMatchingTaskAsCompleted() {
        List<RepairTaskDTO> tasks = new ArrayList<>();
        tasks.add(new RepairTaskDTO("Brake", "Adjust pads", 100000.0, false));
        tasks.add(new RepairTaskDTO("Chain", "Replace", 50560.0, false));
        order.addDiagnosticsResults("Report", tasks);

        RepairTaskDTO taskToComplete = new RepairTaskDTO("Brake", "Adjust pads", 100.0, false);
        order.completeRepairTask(taskToComplete);

        boolean actualCompleted = order.toDTO().getRepairTasks().get(0).isCompleted();
        assertTrue(actualCompleted);
    }

    @Test
    void testCompleteRepairTaskLeavesNonMatchingTaskUnchanged() {
        List<RepairTaskDTO> tasks = new ArrayList<>();
        tasks.add(new RepairTaskDTO("Brake", "Adjust pads", 100000.0, false));
        order.addDiagnosticsResults("Report", tasks);

        RepairTaskDTO otherTask = new RepairTaskDTO("Chain", "Replace", 50560.0, false);
        order.completeRepairTask(otherTask);

        boolean stillIncomplete = order.toDTO().getRepairTasks().get(0).isCompleted();
        assertFalse(stillIncomplete);
    }
}
