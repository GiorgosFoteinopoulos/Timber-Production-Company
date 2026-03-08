package models;

public class OrderLine {
    private TimberProduct product;
    private int quantity;
    private double lineTotal;

    public OrderLine(TimberProduct product, int quantity) {
        if (product == null)
            throw new IllegalArgumentException("Product cannot be null.");
        if (quantity <= 0)
            throw new IllegalArgumentException("Quantity must be positive.");
        this.product = product;
        this.quantity = quantity;
        this.lineTotal = product.getPrice() * quantity;
    }

    public TimberProduct getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getLineTotal() {
        return lineTotal;
    }

    @Override
    public String toString() {
        return String.format("  %-30s x%-3d @ €%-8.2f = €%.2f",
                product.getName(), quantity, product.getPrice(), lineTotal);
    }

}
