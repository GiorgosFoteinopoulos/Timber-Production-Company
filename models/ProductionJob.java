package models;

import java.util.ArrayList;
import java.util.List;

import enums.JobStatus;
import exceptions.EmptyRequestException;
import exceptions.InsufficientStockException;
import interfaces.CuttingStrategy;
import interfaces.JobObserver;
import interfaces.TransportStrategy;

public class ProductionJob {
    private int jobId;
    private ForestWorker worker;
    private List<OrderLine> lines;
    private JobStatus status;
    private CuttingStrategy cuttingStrategy;
    private TransportStrategy transportStrategy;
    private List<JobObserver> observers;
    private double productCost;
    private double cuttingCost;
    private double transportCost;
    private double totalCost;

    public ProductionJob(int jobId, ForestWorker worker, List<OrderLine> requestList, CuttingStrategy cuttingStrategy,
            TransportStrategy transportStrategy) {
        this.jobId = jobId;
        this.worker = worker;
        this.lines = new ArrayList<>();
        this.cuttingStrategy = cuttingStrategy;
        this.observers = new ArrayList<>();
        this.status = JobStatus.PENDING;
        this.totalCost = 0;
    }

    public void checkout() throws EmptyRequestException, InsufficientStockException {
        if (lines.isEmpty())
            throw new EmptyRequestException("Cannot place a job with an empty request list.");

        for (OrderLine line : lines)
            line.getProduct().reduceStock(line.getQuantity());

        productCost = lines.stream().mapToDouble(OrderLine::getLineTotal).sum();
        cuttingCost = cuttingStrategy.calculateCuttingCost(lines);
        transportCost = transportStrategy.calculateTransportCost(lines);
        totalCost = productCost + cuttingCost + transportCost;

        updateStatus(JobStatus.HARVESTING);
    }

    public void updateStatus(JobStatus newStatus) {
        if (status == JobStatus.CANCELLED)
            throw new IllegalStateException("Cannot update a cancelled job.");
        if (status == JobStatus.DELIVERED)
            throw new IllegalStateException("Job #" + jobId + " is already delivered.");
        this.status = newStatus;
        notifyObservers();
    }

    public void cancel() {
        if (status == JobStatus.DELIVERED)
            throw new IllegalStateException("Cannot cancel a job that has already been delivered.");
        if (status == JobStatus.CANCELLED)
            throw new IllegalStateException("Job #" + jobId + " is already cancelled.");
        this.status = JobStatus.CANCELLED;
        notifyObservers();
    }

    public void dispatch() {
        updateStatus(JobStatus.DISPATCHED);
    }

    public void deliver() {
        updateStatus(JobStatus.DELIVERED);
    }

    public void addObserver(JobObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers() {
        for (JobObserver obs : observers)
            obs.onJobUpdated(this);
    }

    public int getJobId() {
        return jobId;
    }

    public ForestWorker getWorker() {
        return worker;
    }

    public List<OrderLine> getLines() {
        return lines;
    }

    public JobStatus getStatus() {
        return status;
    }

    public double getProductCost() {
        return productCost;
    }

    public double getCuttingCost() {
        return cuttingCost;
    }

    public double getTransportCost() {
        return transportCost;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public CuttingStrategy getCuttingStrategy() {
        return cuttingStrategy;
    }

    public TransportStrategy getTransportStrategy() {
        return transportStrategy;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Job #%d | Worker: %s | Status %s%n", jobId, worker.getUsername(), status));
        sb.append(String.format("    Cutting     : %s%n", cuttingStrategy.getMethodName()));
        sb.append(" Lines:%n".formatted());
        for (OrderLine line : lines)
            sb.append("   ").append(line).append("\n");
        sb.append(String.format("  Product cost  : €%.2f%n", productCost));
        sb.append(String.format("  Cutting cost  : €%.2f%n", cuttingCost));
        sb.append(String.format("  Transport cost: €%.2f%n", transportCost));
        sb.append(String.format("  ─────────────────────────────%n"));
        sb.append(String.format("  TOTAL         : €%.2f", totalCost));
        return sb.toString();
    }
}
