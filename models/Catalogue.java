package models;

import exceptions.JobNotFoundException;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Catalogue {

    private List<TimberProduct> products;

    public Catalogue() {
        products = new ArrayList<>();
    }

    public void addProduct(TimberProduct product) {
        if (product == null)
            throw new IllegalArgumentException("Cannot add a null product.");
        products.add(product);
    }

    public boolean removeProduct(int productId) {
        return products.removeIf(p -> p.getProductId() == productId);
    }

    public TimberProduct findById(int productId) throws JobNotFoundException {
        for (TimberProduct p : products) {

            if (p.getProductId() == productId)
                return p;
        }
        throw new JobNotFoundException("Product #" + productId + " not found in catalogue.");
    }

    public List<TimberProduct> filter(Predicate<TimberProduct> predicate) {
        return products.stream().filter(predicate).collect(Collectors.toList());
    }

    public List<TimberProduct> getAll() {
        return new ArrayList<>(products);
    }

    public boolean isEmpty() {
        return products.isEmpty();
    }

    @Override
    public String toString() {
        if (products.isEmpty())
            return "  (empty catalogue)\n";
        StringBuilder sb = new StringBuilder();
        for (TimberProduct p : products)
            sb.append("  . ").append(p).append("\n");
        return sb.toString();
    }

}
