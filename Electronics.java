package org.example;

class Electronics extends Product {
    private int warranty; // in months
    private String brand;

    public Electronics(int productID, String name, double price, int warranty, String brand) {
        super(productID, name, price);
        this.warranty = warranty;
        this.brand = brand;
    }

    public void getWarrantyDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Warranty: " + warranty + " months");
    }
}
