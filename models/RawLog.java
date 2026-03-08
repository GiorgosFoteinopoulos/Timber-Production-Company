package models;

public class RawLog extends TimberProduct {

    private double lengthMeters;
    private double diameterCm;
    private String harvestZone;

    public RawLog(int productId, String name, double price, int stockQuantity, Mill mill, String woodSpecies,
            String certificationCode, double lengthMeters, double diameterCm, String harvestZone) {
        super(productId, name, price, stockQuantity, mill, woodSpecies, certificationCode);
        if (lengthMeters <= 0)
            throw new IllegalArgumentException("Log length must be positive.");
        if (diameterCm <= 0)
            throw new IllegalArgumentException("Log diameter must be positive.");
        this.lengthMeters = lengthMeters;
        this.diameterCm = diameterCm;
        this.harvestZone = harvestZone.trim();
    }

    public double getVolumeCubicMeters() {
        double radiusM = (diameterCm / 100.0) / 2.0;
        return Math.PI * radiusM * radiusM * lengthMeters;
    }

    public double getLengthMeters() {
        return lengthMeters;
    }

    public double getDiameterCm() {
        return diameterCm;
    }

    public String getHarvestZone() {
        return harvestZone;
    }

    @Override
    public String getCategory() {
        return "RawLog";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | %.1fm x ⌀%.0fcm | Zone: %s | Vol: %.3f m³",
                lengthMeters, diameterCm, harvestZone, getVolumeCubicMeters());
    }
}
