package models;

public class Mill extends User {
    private String millName;
    private String location;
    private Catalogue catalogue;

    public Mill(int userId, String username, String password, String fullName, String millName, String location) {
        super(userId, username, password, fullName);
        this.millName = millName.trim();
        this.location = location.trim();
        this.catalogue = new Catalogue();
    }

    public void listProduct(TimberProduct product) {
        catalogue.addProduct(product);
    }

    public boolean removeProduct(int productId) {
        return catalogue.removeProduct(productId);
    }

    public Catalogue getCatalogue() {
        return catalogue;
    }

    public String getMillName() {
        return millName;
    }

    public String getLocation() {
        return location;
    }

    @Override
    public String getRole() {
        return "Mill";
    }

    @Override
    public String toString() {
        return super.toString() + " | Mill: " + millName + " (" + location + ")";
    }

}
