package com.example;

public class Product {

    
    private String id;
    private String name;
    private double price;
    private int stock;

   
    public Product(String id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

   
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    
    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        
        if (price < 0) {
            System.out.println("Error: el precio no puede ser negativo.");
        } else {
            this.price = price;
        }
    }

    public void setStock(int stock) {
        
        if (stock < 0) {
            System.out.println("Error: el stock no puede ser negativo.");
        } else {
            this.stock = stock;
        }
    }

    
    @Override
    public String toString() {
        return "Producto [ID: " + id + ", Nombre: " + name + ", Precio: " + price + ", Stock: " + stock + "]";
    }
}
