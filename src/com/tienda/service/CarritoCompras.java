package com.tienda.service;

import com.tienda.model.Producto;
import java.util.ArrayList;
import java.util.List;

public class CarritoCompras {
    private List<ItemCarrito> items;

    public CarritoCompras() {
        this.items = new ArrayList<>();
    }

    // Clase interna para asociar Producto y Cantidad
    private static class ItemCarrito {
        Producto producto;
        int cantidad;

        ItemCarrito(Producto producto, int cantidad) {
            this.producto = producto;
            this.cantidad = cantidad;
        }
    }

    public void agregarProducto(Producto producto, int cantidad) {
        if (producto.reducirStock(cantidad)) {
            items.add(new ItemCarrito(producto, cantidad));
            System.out.println("✅ Agregado: " + cantidad + "x " + producto.getNombre());
        } else {
            System.out.println("❌ Stock insuficiente para: " + producto.getNombre());
        }
    }

    public double calcularTotal() {
        double total = 0;
        for (ItemCarrito item : items) {
            // Polimorfismo en acción: llama al método correspondiente según el objeto
            total += item.producto.calcularPrecioFinal() * item.cantidad;
        }
        return total;
    }

    public void mostrarResumen() {
        System.out.println("\n--- RESUMEN DE LA COMPRA ---");
        for (ItemCarrito item : items) {
            System.out.printf("- %s (x%d) -> $%.2f c/u%n",
                    item.producto.getNombre(),
                    item.cantidad,
                    item.producto.calcularPrecioFinal());
        }
        System.out.printf("TOTAL FINAL: $%.2f%n", calcularTotal());
    }
}