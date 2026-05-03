package se.kth.iv1350.repairelectricbike.startup;

import se.kth.iv1350.repairelectricbike.controller.Controller;
import se.kth.iv1350.repairelectricbike.integration.RegistryCreator;
import se.kth.iv1350.repairelectricbike.view.View;

/** CLI entry: wires registries, controller, and hard-coded view scenario. */
public class Main {
    /**
     * Program entry.
     *
     * @param args unused
     */
    public static void main(String[] args) {
        RegistryCreator creator = new RegistryCreator();
        Controller controller = new Controller(creator);
        View view = new View(controller);
        view.run();
    }
}
