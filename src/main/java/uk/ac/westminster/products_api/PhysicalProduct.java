//Line 1: finish this sentence — "A PhysicalProduct IS-A Product
//because…". Line 2: name one other class a shop system might
//have that would NOT pass this test, and say why.

package uk.ac.westminster.products_api;

public class PhysicalProduct extends Product implements Discountable {
    private double weightKg;
    private String dimentions;
    private double discountedPrice;

    public PhysicalProduct() {

    }

    public PhysicalProduct(Long id, String name, double price, double weightKg, String dimentions) {
        super(id, name, price);
        this.weightKg = weightKg;
        this.dimentions = dimentions;

    }

    public double getWeightKg() {
        return weightKg;
    }

    public String getDimentions() {
        return dimentions;
    }

    @Override
    public String getSummary() {
        return "Physical: " + getName()
                + " Weight :" + weightKg;
    }

    @Override
    public void applyDiscount(double rate) {
        double capped = Math.min(rate, 0.20);
        this.discountedPrice = getPrice() * (1 - capped);
    }

    @Override
    public double getDiscountedPrice() {
        return discountedPrice;
    }
}



