package com.example;

public class Main {

    public static void main(String[] args) {

        
        Product producto1 = new Product("P123", "Gorra", 39.5, 90);
        Product producto2 = new Product("P456", "Camiseta", 25.5, 100);

        
        producto1.setStock(45);
        producto2.setPrice(19.99);

      
        System.out.println("Producto 1:");
        System.out.println("ID: " + producto1.getId());
        System.out.println("Nombre: " + producto1.getName());
        System.out.println("Precio: " + producto1.getPrice());
        System.out.println("Stock: " + producto1.getStock());

        System.out.println();

        System.out.println("Producto 2:");
        System.out.println("ID: " + producto2.getId());
        System.out.println("Nombre: " + producto2.getName());
        System.out.println("Precio: " + producto2.getPrice());
        System.out.println("Stock: " + producto2.getStock());

        System.out.println();

        
        System.out.println(producto1);
        System.out.println(producto2);
    }
}
