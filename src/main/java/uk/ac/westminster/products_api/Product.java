package uk.ac.westminster.products_api;

public class Product {
    private Long id;
    private String name;
    private double price;

    public Product(){

    }

    public Product(Long id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // adding getters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Tute 2 : activity 3 ( 15 ) name got dissapeared cuz i commented the getter of the name
    // also the id and price is not i haven't comment that getters?
    public String getName() {
        return name;
    }




    public double getPrice() {
        return price;
    }


}
