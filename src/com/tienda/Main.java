package com.tienda;

import com.tienda.model.*;
import com.tienda.service.CarritoCompras;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Producto> catalogo = new ArrayList<>();
        CarritoCompras carrito = new CarritoCompras();

        // 📦 Carga de inventario inicial (puedes modificarlo después en el menú)
        catalogo.add(new ProductoFisico("Effective Java (Libro)", 45.0, 10, 1.2));
        catalogo.add(new ProductoDigital("Clean Code (eBook)", 30.0, 50, 4.5));

        int opcion = 0;
        while (opcion != 6) {
            System.out.println("\n========================================");
            System.out.println(" 🛒 SISTEMA DE GESTIÓN DE TIENDA POO ");
            System.out.println("========================================");
            System.out.println("1. 📦 Ver catálogo y stock disponible");
            System.out.println("2. ➕ Crear un nuevo producto en el inventario");
            System.out.println("3. 🔄 Modificar cantidad de stock de un producto");
            System.out.println("4. 🛒 Agregar producto al carrito de compras");
            System.out.println("5. 🧾 Ver ticket de compra y pagar");
            System.out.println("6. 🚪 Salir del sistema");
            System.out.print("👉 Elige una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Por favor, ingresa un número válido.");
                continue;
            }

            switch (opcion) {
                case 1:
                    mostrarCatalogo(catalogo);
                    break;
                case 2:
                    crearProducto(scanner, catalogo);
                    break;
                case 3:
                    modificarStock(scanner, catalogo);
                    break;
                case 4:
                    agregarAlCarrito(scanner, catalogo, carrito);
                    break;
                case 5:
                    carrito.mostrarResumen();
                    break;
                case 6:
                    System.out.println("👋 ¡Gracias por usar el sistema! Hasta pronto.");
                    break;
                default:
                    System.out.println("❌ Opción no válida. Inténtalo de nuevo.");
            }
        }
        scanner.close();
    }

    // --- MÉTODOS AUXILIARES PARA MANTENER EL CÓDIGO LIMPIO ---

    private static void mostrarCatalogo(List<Producto> catalogo) {
        System.out.println("\n--- 📦 CATÁLOGO DE PRODUCTOS ---");
        if (catalogo.isEmpty()) {
            System.out.println("El catálogo está vacío.");
            return;
        }
        for (int i = 0; i < catalogo.size(); i++) {
            Producto p = catalogo.get(i);
            System.out.printf("%d. [%s] - Precio Base: $%.2f | Stock disponible: %d%n",
                    i + 1, p.getNombre(), p.getPrecioBase(), p.getStock());
        }
    }

    private static void crearProducto(Scanner scanner, List<Producto> catalogo) {
        System.out.println("\n--- ➕ CREAR NUEVO PRODUCTO ---");
        System.out.println("1. Producto Físico (Calcula envío por peso)");
        System.out.println("2. Producto Digital (Tiene 10% de descuento)");
        System.out.print("👉 Elige el tipo (1 o 2): ");

        try {
            int tipo = Integer.parseInt(scanner.nextLine());
            System.out.print("Nombre del producto: ");
            String nombre = scanner.nextLine();
            System.out.print("Precio base ($): ");
            double precio = Double.parseDouble(scanner.nextLine());
            System.out.print("Cantidad en stock inicial: ");
            int stock = Integer.parseInt(scanner.nextLine());

            if (tipo == 1) {
                System.out.print("Peso en Kg: ");
                double peso = Double.parseDouble(scanner.nextLine());
                catalogo.add(new ProductoFisico(nombre, precio, stock, peso));
                System.out.println("✅ Producto Físico agregado al inventario exitosamente.");
            } else if (tipo == 2) {
                System.out.print("Tamaño en MB: ");
                double mb = Double.parseDouble(scanner.nextLine());
                catalogo.add(new ProductoDigital(nombre, precio, stock, mb));
                System.out.println("✅ Producto Digital agregado al inventario exitosamente.");
            } else {
                System.out.println("❌ Tipo de producto no reconocido.");
            }
        } catch (Exception e) {
            System.out.println("❌ Error en los datos ingresados. Operación cancelada.");
        }
    }

    private static void modificarStock(Scanner scanner, List<Producto> catalogo) {
        mostrarCatalogo(catalogo);
        if (catalogo.isEmpty()) return;

        try {
            System.out.print("\n👉 Ingresa el número del producto a modificar: ");
            int indice = Integer.parseInt(scanner.nextLine()) - 1;

            if (indice >= 0 && indice < catalogo.size()) {
                Producto p = catalogo.get(indice);
                System.out.print("Nuevo stock para '" + p.getNombre() + "': ");
                int nuevoStock = Integer.parseInt(scanner.nextLine());
                p.setStock(nuevoStock);
                System.out.println("✅ Stock actualizado correctamente.");
            } else {
                System.out.println("❌ Número de producto no encontrado.");
            }
        } catch (Exception e) {
            System.out.println("❌ Error al ingresar el número.");
        }
    }

    private static void agregarAlCarrito(Scanner scanner, List<Producto> catalogo, CarritoCompras carrito) {
        mostrarCatalogo(catalogo);
        if (catalogo.isEmpty()) return;

        try {
            System.out.print("\n👉 Elige el número del producto que deseas comprar: ");
            int indice = Integer.parseInt(scanner.nextLine()) - 1;

            if (indice >= 0 && indice < catalogo.size()) {
                Producto p = catalogo.get(indice);
                System.out.print("¿Cuántas unidades deseas llevar?: ");
                int cantidad = Integer.parseInt(scanner.nextLine());
                carrito.agregarProducto(p, cantidad);
            } else {
                System.out.println("❌ Número de producto no encontrado.");
            }
        } catch (Exception e) {
            System.out.println("❌ Error al ingresar la cantidad.");
        }
    }
}