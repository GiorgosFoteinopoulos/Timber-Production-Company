package models;

import java.util.List;

public class Admin extends User {
    private List<ProductionJob> allJobs;
    private List<User> allUsers;
    private OperationsLogger logger;

    public Admin(int userId, String username, String password, String fullName, List<ProductionJob> alljobs,
            List<User> allUsers, OperationsLogger logger) {
        super(userId, username, password, fullName);
        this.allJobs = alljobs;
        this.allUsers = allUsers;
        this.logger = logger;
    }

    public void viewAllJobs() {
        System.out.println("\n====== ALL PRODUCTION JOBS (" + allJobs.size() + ") ==========");
        if (allJobs.isEmpty()) {
            System.out.println(" No jobs yet.");
            return;
        }

        for (ProductionJob j : allJobs) {
            System.out.println(" ----------------------------------");
            System.out.println(" " + j);
        }
    }

    public void cancelJob(int jobId) {
        for (ProductionJob j : allJobs) {
            if (j.getJobId() == jobId) {
                j.cancel();
                System.out.println(" Job #" + jobId + " has been cancelled.");
                return;
            }
        }
        System.out.println(" Job #" + jobId + " not found.");
    }

    public String generateReport() {
        long delivered = allJobs.stream().filter(j -> j.getStatus().name().equals("DELIVERED")).count();
        long cancelled = allJobs.stream().filter(j -> j.getStatus().name().equals("CANCELLED")).count();
        long inProgress = allJobs.size() - delivered - cancelled;
        double revenue = allJobs.stream().mapToDouble(ProductionJob::getTotalCost).sum();

        return String.format(
                "%n====== TIMBER COMPANY REPORT ======%n" +
                        "  Total jobs   : %d%n" +
                        "  Delivered    : %d%n" +
                        "  In progress  : %d%n" +
                        "  Cancelled    : %d%n" +
                        "  Total revenue: €%.2f%n" +
                        "  Registered users: %d%n" +
                        "====================================",
                allJobs.size(), delivered, inProgress, cancelled, revenue, allUsers.size());
    }

    public OperationsLogger getLogger() {
        return logger;
    }

    @Override
    public String getRole() {
        return "Admin";
    }
}
