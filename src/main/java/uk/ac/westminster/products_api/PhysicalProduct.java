package uk.ac.westminster.products_api;

// A PhysicalProduct IS-A Product because it is a kind of item the shop sells, with an id, name and price.
// A ShoppingCart would NOT pass this test: a cart contains products (HAS-A), it is not itself a product.
public class PhysicalProduct extends Product {
    private double weightKg;
    private String dimensions;

    // (a) no-arg constructor for Jackson
    public PhysicalProduct() {
    }

    // (b) full constructor
    public PhysicalProduct(Long id, String name, double price,
                           double weightKg, String dimensions) {
        super(id, name, price);   // MUST be the first statement
        this.weightKg = weightKg;
        this.dimensions = dimensions;
    }

    // (c) getters
    public double getWeightKg() {
        return weightKg;
    }

    public String getDimensions() {
        return dimensions;
    }
}