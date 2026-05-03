package se.kth.iv1350.repairelectricbike.model;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import se.kth.iv1350.repairelectricbike.model.dto.BikeDTO;
import se.kth.iv1350.repairelectricbike.model.dto.CustomerDTO;
import se.kth.iv1350.repairelectricbike.model.dto.RepairOrderDTO;
import se.kth.iv1350.repairelectricbike.model.dto.RepairTaskDTO;

/** Builds a plain-text receipt string from a {@link RepairOrder}. */
public class Receipt {
    private static final String DATE_TIME_PATTERN = "yyyy-MM-dd HH:mm";
    private static final Locale RECEIPT_LOCALE = Locale.ENGLISH;

    private RepairOrder order;

    /**
     * @param order order to summarize on the receipt
     */
    public Receipt(RepairOrder order) {
        this.order = order;
    }

    /** @return multi-line receipt for display or printing */
    public String createReceipt() {
        RepairOrderDTO orderDto = this.order.toDTO();
        CustomerDTO customer = orderDto.getCustomer();
        BikeDTO bike = orderDto.getBike();
        String registered = formatDateTime(orderDto.getDate());
        String estimated = formatDateTime(orderDto.getEstimatedCompletionDate());
        String diagnosticsSection = formatDiagnosticsSection(orderDto.getReport());
        String proposedWorkSection = formatProposedWorkSection(orderDto.getRepairTasks());

        return String.format(RECEIPT_LOCALE, """
            ============================================================
            REPAIR ELECTRIC BIKE — SERVICE RECEIPT
            ============================================================
            Order #%d                          Status: %s
            ----------------------------
            Customer: %s
            Phone Number: %s
            Email: %s
            --------------------
            Bike Serviced: %s - %s
            Serial Number: %s
            ----------------------------
            Registered:           %s
            Estimated completion: %s
            --------------------
            Service Details
            Customer Problem Description: %s
            ----------------------------
            %s%s            ----------------------------
            Thank you for choosing the workshop.
            ----------------------------
            """,
                orderDto.getId(),
                orderDto.getState(),
                customer.getName(),
                customer.getPhoneNumber(),
                customer.getEmail(),
                bike.getBrand(),
                bike.getModel(),
                bike.getSerialNumber(),
                registered,
                estimated,
                orderDto.getProblemDescription(),
                diagnosticsSection,
                proposedWorkSection);
    }

    private static String formatDiagnosticsSection(String report) {
        if (report == null || report.isBlank()) {
            return "";
        }
        return String.format(RECEIPT_LOCALE, """
            Workshop diagnostics
            %s
            ----------------------------
            """, report.strip());
    }

    private static String formatProposedWorkSection(List<RepairTaskDTO> tasks) {
        if (tasks == null || tasks.isEmpty()) {
            return """
            Proposed work
            (no line items on file)

            """;
        }
        double total = 0;
        StringBuilder lines = new StringBuilder();
        for (RepairTaskDTO task : tasks) {
            total += task.getCost();
            String status = task.isCompleted() ? "done" : "open";
            lines.append(String.format(RECEIPT_LOCALE,
                    "            • %s — %s SEK [%s]%n",
                    task.getName(),
                    String.format(RECEIPT_LOCALE, "%.2f", task.getCost()),
                    status));
            if (task.getDescription() != null && !task.getDescription().isBlank()) {
                lines.append(String.format(RECEIPT_LOCALE,
                        "              %s%n",
                        task.getDescription().strip()));
            }
        }
        return String.format(RECEIPT_LOCALE, """
            Proposed work
            %s            Total (excl. VAT): %s SEK

            """,
                lines.toString(),
                String.format(RECEIPT_LOCALE, "%.2f", total));
    }

    private static String formatDateTime(Date date) {
        if (date == null) {
            return "—";
        }
        return new SimpleDateFormat(DATE_TIME_PATTERN, RECEIPT_LOCALE).format(date);
    }
}
