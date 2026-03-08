package models;

public class EngineeredPanel extends TimberProduct {

    private int layerCount;
    private String bondType;
    private double thicknessMm;

    public EngineeredPanel(int productId, String name, double price, int stockQuantity, Mill mill, String woodSpecies,
            String certificationCode, int layerCount, String bondType, double thicknessMm) {
        super(productId, name, price, stockQuantity, mill, woodSpecies, certificationCode);
        if (layerCount < 1)
            throw new IllegalArgumentException("Layer count must be at least 1.");
        if (thicknessMm <= 0)
            throw new IllegalArgumentException("Thickness must be positive.");
        this.layerCount = layerCount;
        this.bondType = bondType.trim();
        this.thicknessMm = thicknessMm;
    }

    public int getLayerCount() {
        return layerCount;
    }

    public String getBondType() {
        return bondType;
    }

    public double getThicknessMm() {
        return thicknessMm;
    }

    @Override
    public String getCategory() {
        return "EngineeredPanel";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | %d layers | Bond: %s | %.1f mm thick",
                layerCount, bondType, thicknessMm);
    }

}
