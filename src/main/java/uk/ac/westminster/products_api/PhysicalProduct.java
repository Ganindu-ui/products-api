package uk.ac.westminster.products_api;

public class PhysicalProduct extends Product {

    // A PhysicalProduct IS-A Product because it is a type of product.
    // A ShoppingCart is not a Product because it contains products.

    private double weightKg;
    private String dimensions;


    // no args constructor

    public PhysicalProduct(){

    }

    // full constructor

    public PhysicalProduct(Long id, String name, double price, double weightKg, String dimensions){
        super(id, name, price);
        this.weightKg = weightKg;
        this.dimensions = dimensions;
    }



}
