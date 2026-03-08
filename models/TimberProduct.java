package models;

import exceptions.InsufficientStockException;

public abstract class TimberProduct {

    private int productId;
    private String name;
    private double price;
    private int stockQuantity;
    private Mill mill;
    private String woodSpecies;
    private String certificationCode;

    public TimberProduct(int productId, String name, double price, int stockQuantity, Mill mill, String woodSpecies,
            String certificationCode) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Product name cannot be blank.");
        if (price <= 0)
            throw new IllegalArgumentException("Price must be positive");
        if (stockQuantity < 0)
            throw new IllegalArgumentException("Stock cannot be negative");

        this.productId = productId;
        this.name = name.trim();
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.mill = mill;
        this.woodSpecies = woodSpecies;
        this.certificationCode = certificationCode.trim();

    }

    public void reduceStock(int qty) throws InsufficientStockException {
        if (qty > stockQuantity)
            throw new InsufficientStockException(
                    "Insufficient stock for \"" + name + "\". Requested: " + qty + ", Available: " + stockQuantity);
        stockQuantity -= qty;
    }

    public boolean isAvailable() {
        return stockQuantity > 0;
    }

    public abstract String getCategory();

    public int getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public Mill getMill() {
        return mill;
    }

    public String getWoodSpecies() {
        return woodSpecies;
    }

    public String getCertificationCode() {
        return certificationCode;
    }

    @Override
    public String toString() {
        return String.format("[#%d] %-30s | %s | €%-8.2f | Stock: %-4d | %s | Cert: %s",
                productId, name, getCategory(), price, stockQuantity, woodSpecies, certificationCode);
    }

}
