package com.tienda.model;

public abstract class Producto {
        private String nombre;
        protected double precioBase;
        private int stock;

        public Producto(String nombre, double precioBase, int stock) {
            this.nombre = nombre;
            this.precioBase = precioBase;
            this.stock = stock;
        }

        // Método abstracto: obliga a cada clase hija a definir su propia lógica (Polimorfismo)
        public abstract double calcularPrecioFinal();

        public boolean reducirStock(int cantidad) {
            if (cantidad > 0 && cantidad <= this.stock) {
                this.stock -= cantidad;
                return true;
            }
            return false;
        }

        // Getters
        public String getNombre() { return nombre; }
        public double getPrecioBase() { return precioBase; }
        public int getStock() { return stock; }
    // Método para actualizar el stock manualmente
    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        } else {
            System.out.println("❌ El stock no puede ser negativo.");
        }
    }
    }

