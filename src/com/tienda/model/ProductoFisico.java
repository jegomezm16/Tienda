
    package com.tienda.model;

    public class ProductoFisico extends Producto {
        private double pesoKg;

        public ProductoFisico(String nombre, double precioBase, int stock, double pesoKg) {
            super(nombre, precioBase, stock);
            this.pesoKg = pesoKg;
        }

        @Override
        public double calcularPrecioFinal() {
            double costoEnvio = this.pesoKg * 2.5;
            return this.precioBase + costoEnvio;
        }
    }
