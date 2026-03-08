package enums;

public enum JobStatus {
    PENDING("Pending"),
    HARVESTING("Harvesting"),
    PROCESSING("Processing"),
    QUALITY_CHECK("Quality check"),
    DISPATCHED("Dispatched"),
    DELIVERED("Delivered"),
    CANCELLED("Cancelled");

    private final String description;

    private JobStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public String toString() {
        return description;
    }

}