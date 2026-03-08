package models;

import java.util.ArrayList;
import java.util.List;

import exceptions.InsufficientStockException;

public class ForestWorker extends User {

    private String crewCode;
    private List<OrderLine> requestList;
    private List<ProductionJob> jobHistory;

    public ForestWorker(int userId, String username, String password, String fullName, String crewCode) {
        super(userId, username, password, fullName);
        if (crewCode == null || crewCode.isBlank())
            throw new IllegalArgumentException("Crew code cannot be blank.");
        this.crewCode = crewCode.trim();
        this.requestList = new ArrayList<>();
        this.jobHistory = new ArrayList<>();
    }

    public void addToRequest(TimberProduct product, int qty) throws InsufficientStockException {
        if (qty <= 0)
            throw new IllegalArgumentException("Quantity must be positive.");
        if (!product.isAvailable() || product.getStockQuantity() < qty)
            throw new InsufficientStockException(
                    "Not enough stock for \"" + product.getName() + "\"." +
                            "Requested: " + qty + ", Available: " + product.getStockQuantity());

        for (int i = 0; i < requestList.size(); i++) {
            if (requestList.get(i).getProduct().getProductId() == product.getProductId()) {
                int merged = requestList.get(i).getQuantity() + qty;
                requestList.set(i, new OrderLine(product, merged));
                return;
            }
        }
        requestList.add(new OrderLine(product, qty));
    }

    public boolean removeFromRequest(int productId) {
        return requestList.removeIf(line -> line.getProduct().getProductId() == productId);
    }

    public void clearRequest() {
        requestList.clear();
    }

    public void addJob(ProductionJob job) {
        jobHistory.add(job);
    }

    public double getRequestTotal() {
        double total = 0;
        for (OrderLine line : requestList)
            total += line.getLineTotal();
        return total;
    }

    public boolean isRequestEmpty() {
        return requestList.isEmpty();
    }

    public String getCrewCode() {
        return crewCode;
    }

    public List<OrderLine> getRequestList() {
        return requestList;
    }

    public List<ProductionJob> getJobHistory() {
        return jobHistory;
    }

    @Override
    public String getRole() {
        return "ForestWorker;";
    }

    @Override
    public String toString() {
        return super.toString() + " | Crew: " + crewCode +
                " | Pending request lines: " + requestList.size();
    }

}
