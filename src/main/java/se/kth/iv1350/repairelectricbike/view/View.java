package se.kth.iv1350.repairelectricbike.view;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import se.kth.iv1350.repairelectricbike.controller.Controller;
import se.kth.iv1350.repairelectricbike.model.dto.BikeDTO;
import se.kth.iv1350.repairelectricbike.model.dto.CustomerDTO;
import se.kth.iv1350.repairelectricbike.model.dto.RepairOrderDTO;
import se.kth.iv1350.repairelectricbike.model.dto.RepairTaskDTO;

/**
 * Hard-coded scenario: calls the controller in a fixed order and prints every value the
 * controller returns. Dates supplied from this class use {@code new Date()} only (today).
 */
public class View {
    private final Controller controller;

    /**
     * @param controller application controller for all operations
     */
    public View(Controller controller) {
        this.controller = controller;
    }

    /**
     * Runs the scripted basic flow once and prints all returned data to standard output.
     */
    public void run() {
        Date today = new Date();

        System.out.println("=== Repair Electric Bike — hard-coded run ===\n");

        System.out.println("--- findCustomer (unknown phone) ---");
        CustomerDTO missingCustomer = controller.findCustomer("0000000000");
        printCustomerReturn(missingCustomer);

        System.out.println("\n--- findCustomer (seeded customer) ---");
        String seededPhone = "0723213223";
        CustomerDTO customer = controller.findCustomer(seededPhone);
        printCustomerReturn(customer);

        BikeDTO bike = customer.getBikes().get(0);
        String problem = "Battery is not working";

        System.out.println("\n--- createRepairOrder (void); then inspect active list ---");
        controller.createRepairOrder(problem, today, customer, bike);
        List<RepairOrderDTO> activeAfterCreate = controller.getActiveRepairOrders();
        printRepairOrderListReturn(activeAfterCreate);

        System.out.println("\n--- getRepairOrder(1) ---");
        RepairOrderDTO orderAfterCreate = controller.getRepairOrder(1);
        printRepairOrderReturn(orderAfterCreate);

        List<RepairTaskDTO> tasks = new ArrayList<>();
        tasks.add(new RepairTaskDTO("Replace battery", "Buy new battery", 2250.0, false));

        System.out.println("\n--- enterDiagnosticsResults (void); then reload order ---");
        controller.enterDiagnosticsResults("Battery is broken", tasks);
        RepairOrderDTO orderAfterDiagnostics = controller.getRepairOrder(1);
        printRepairOrderReturn(orderAfterDiagnostics);

        System.out.println("\n--- completeRepairTask (void); then reload order ---");
        controller.completeRepairTask(
                new RepairTaskDTO("Replace battery", "Buy new battery", 2250.0, true));
        RepairOrderDTO orderAfterTask = controller.getRepairOrder(1);
        printRepairOrderReturn(orderAfterTask);

        System.out.println("\n--- finalizeRepairOrder (void); then reload order ---");
        controller.finalizeRepairOrder();
        RepairOrderDTO orderReady = controller.getRepairOrder(1);
        printRepairOrderReturn(orderReady);

        System.out.println("\n--- findRepairOrder (same phone) ---");
        RepairOrderDTO found = controller.findRepairOrder(seededPhone);
        printRepairOrderReturn(found);

        System.out.println("\n--- acceptRepairOrder (void; receipt follows on System.out) ---");
        controller.acceptRepairOrder();
        RepairOrderDTO orderAccepted = controller.getRepairOrder(1);
        printRepairOrderReturn(orderAccepted);

        System.out.println("\n--- getActiveRepairOrders after acceptance (expect empty) ---");
        printRepairOrderListReturn(controller.getActiveRepairOrders());

        System.out.println("\n=== End of hard-coded run ===");
    }

    private void printCustomerReturn(CustomerDTO customer) {
        if (customer == null) {
            System.out.println("null");
            return;
        }
        System.out.println("name: " + customer.getName());
        System.out.println("email: " + customer.getEmail());
        System.out.println("phoneNumber: " + customer.getPhoneNumber());
        System.out.println("bikes:");
        List<BikeDTO> bikes = customer.getBikes();
        for (int i = 0; i < bikes.size(); i++) {
            System.out.println("  [" + i + "]");
            printBikeReturn(bikes.get(i));
        }
    }

    private void printBikeReturn(BikeDTO bike) {
        System.out.println("    brand: " + bike.getBrand());
        System.out.println("    model: " + bike.getModel());
        System.out.println("    serialNumber: " + bike.getSerialNumber());
    }

    private void printRepairOrderListReturn(List<RepairOrderDTO> orders) {
        System.out.println("size: " + orders.size());
        for (int i = 0; i < orders.size(); i++) {
            System.out.println("--- list index " + i + " ---");
            printRepairOrderReturn(orders.get(i));
        }
    }

    private void printRepairOrderReturn(RepairOrderDTO order) {
        System.out.println("id: " + order.getId());
        System.out.println("date: " + order.getDate());
        System.out.println("estimatedCompletionDate: " + order.getEstimatedCompletionDate());
        System.out.println("state: " + order.getState());
        System.out.println("problemDescription: " + order.getProblemDescription());
        System.out.println("report: " + order.getReport());
        System.out.println("customer:");
        printCustomerReturn(order.getCustomer());
        System.out.println("bike:");
        printBikeReturn(order.getBike());
        System.out.println("repairTasks:");
        List<RepairTaskDTO> taskList = order.getRepairTasks();
        if (taskList == null) {
            System.out.println("null");
            return;
        }
        for (int i = 0; i < taskList.size(); i++) {
            RepairTaskDTO task = taskList.get(i);
            System.out.println("  [" + i + "] name: " + task.getName());
            System.out.println("       description: " + task.getDescription());
            System.out.println("       cost: " + task.getCost());
            System.out.println("       completed: " + task.isCompleted());
        }
    }
}
