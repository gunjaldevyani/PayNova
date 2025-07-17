package com.noovacore.Home;

public class Product {
    private String name;
    private int quantity;
    private double unitPrice;

    public Product(String name, int quantity, double unitPrice) {
        this.name = name;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }
    public String getName() {
        return name;
    }
     public int getQuantity() {
        return quantity;
     }
      public double unitPrice() {
        return unitPrice;
      }
      public double getAmount() {
        return quantity * unitPrice;
      }
    
}
