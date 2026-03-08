package models;

public class ProcessedLumber extends TimberProduct {

    private String dimensions;
    private String finish;
    private boolean kilnDried;

    public ProcessedLumber(int productId, String name, double price, int stockQuantiy, Mill mill, String woodSpecies,
            String certificationCode, String dimensions, String finish, boolean kilnDried) {
        super(productId, name, price, stockQuantiy, mill, woodSpecies, certificationCode);
        if (dimensions == null || dimensions.isBlank())
            throw new IllegalArgumentException("Dimensions cannot be blank");
        this.dimensions = dimensions;
        this.finish = finish.trim();
        this.kilnDried = kilnDried;
    }

    public String getDimensions() {
        return dimensions;
    }

    public String getFinish() {
        return finish;
    }

    public boolean iskilnDried() {
        return kilnDried;
    }

    @Override
    public String getCategory() {
        return " ProcessedLumber";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | %s | Finish: %s | Kiln-dried: %s",
                dimensions, finish, kilnDried ? "Yes" : "No");
    }
}
