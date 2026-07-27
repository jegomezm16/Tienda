package com.tienda.model;

public class ProductoDigital extends Producto {
    private double tamanoMB;

    public ProductoDigital(String nombre, double precioBase, int stock, double tamanoMB) {
        super(nombre, precioBase, stock);
        this.tamanoMB = tamanoMB;
    }

    @Override
    public double calcularPrecioFinal() {
        // 10% de descuento por no requerir envío físico
        return this.precioBase * 0.90;
    }
}