package com.elmansouri.entites;

public class Order {
    private String id;
    private String product;
    private int quantity;

    // Constructeur par défaut obligatoire pour Jackson
    public Order() {
    }

    public Order(String id, String product, int quantity) {
        this.id = id;
        this.product =product;
        this.quantity = quantity;
    }

    public String getId() {
        return id;
    }
    public String getProduct() {
        return product;
    }
    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return "Order[id=" + id + ", product=" + product + ", quantity=" + quantity + "]";
    }

}
