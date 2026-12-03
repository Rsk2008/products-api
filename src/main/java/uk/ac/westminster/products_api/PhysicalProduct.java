//Line 1: finish this sentence — "A PhysicalProduct IS-A Product
//because…". Line 2: name one other class a shop system might
//have that would NOT pass this test, and say why.

package uk.ac.westminster.products_api;

public class PhysicalProduct extends Product{
    private double weightKg;
    private String dimentions;

    public PhysicalProduct(){

    }

    public PhysicalProduct(long id,String name,double price,double weightKg,String dimentions){
        super(id,name,price);
        this.weightKg=weightKg;
        this.dimentions=dimentions;
    }

    public double getWeightKg(){
        return getWeightKg();
    }

    public String getDimentions(){
        return getDimentions();
    }
}



