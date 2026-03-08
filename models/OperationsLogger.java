package models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import interfaces.JobObserver;

public class OperationsLogger implements JobObserver {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd- HH:mm:ss");

    private List<String> log;

    public OperationsLogger() {
        log = new ArrayList<>();
    }

    @Override
    public void onJobUpdated(ProductionJob job) {
        String entry = String.format("[%s] Job #%d | Worker: %-15s | Status: %s | Total: €%.2f",
                LocalDateTime.now().format(FMT),
                job.getJobId(),
                job.getWorker().getUsername(),
                job.getStatus(),
                job.getTotalCost());
        log.add(entry);
    }

    public void printAllLogs() {
        System.out.println("\n=========== OPERATIONS LOG (" + log.size() + " entries) ========");
        if (log.isEmpty()) {
            System.out.println(" No log entries yet.");
            return;
        }
        for (String entry : log)
            System.out.println(" " + entry);
    }

    public List<String> getLog() {
        return log;
    }
}