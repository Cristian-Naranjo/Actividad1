package com.example;

public class Product {

    // Atributos de instancia
    private String id;
    private String name;
    private double price;
    private int stock;

    // Constructor
    public Product(String id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    // Getters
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

    // Setters
    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        // Validación básica: el precio no puede ser negativo
        if (price < 0) {
            System.out.println("Error: el precio no puede ser negativo.");
        } else {
            this.price = price;
        }
    }

    public void setStock(int stock) {
        // Validación básica: el stock no puede ser negativo
        if (stock < 0) {
            System.out.println("Error: el stock no puede ser negativo.");
        } else {
            this.stock = stock;
        }
    }

    // Método toString
    @Override
    public String toString() {
        return "Producto [ID: " + id + ", Nombre: " + name + ", Precio: " + price + ", Stock: " + stock + "]";
    }
}
