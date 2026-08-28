package com.example;

public class Main {

    public static void main(String[] args) {

        // Crear al menos dos objetos de la clase Product
        Product producto1 = new Product("P123", "Laptop", 1200.0, 50);
        Product producto2 = new Product("P456", "Mouse", 25.5, 100);

        // Usar los setters para modificar al menos un atributo de cada objeto
        producto1.setStock(45);
        producto2.setPrice(19.99);

        // Usar los getters para imprimir en consola los valores de al menos dos atributos de cada objeto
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

        // También podemos usar el método toString() para ver el objeto completo
        System.out.println(producto1);
        System.out.println(producto2);
    }
}
