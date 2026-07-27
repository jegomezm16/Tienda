# 🛒 Sistema de Gestión de Tienda E-commerce (CLI en Java)

Aplicación interactiva desarrollada en **Java** basada en una interfaz de línea de comandos (CLI), diseñada para demostrar buenas prácticas de programación, arquitectura modular y los pilares fundamentales de la **Programación Orientada a Objetos (POO)**.

---

## 🚀 Características Principales

- **Modelado con POO:** Uso avanzado de herencia, polimorfismo y clases abstractas para gestionar distintos tipos de productos.
- **Gestión Dinámica de Inventario:** Permite agregar nuevos productos al sistema, listar el catálogo actual y modificar existencias de stock en tiempo real.
- **Carrito de Compras:** Funcionalidad interactiva para simular compras, calcular subtotales y gestionar transacciones.
- **Robustez y Manejo de Errores:** Implementación de bloques `try-catch` y validaciones estrictas de entradas por consola para evitar caídas de la aplicación ante errores del usuario.

---

## 🛠️ Tecnologías y Arquitectura

- **Lenguaje:** Java 
- **Estructura de Datos:** `ArrayList` para almacenamiento en memoria.
- **Interacción:** `Scanner` para entrada de datos por consola.
- **Control de Versiones:** Git y GitHub.

El proyecto cuenta con una estructura de paquetes limpia y escalable:
```text
src/
└── com/
    └── tienda/
        ├── Main.java                # Menú interactivo principal y lógica de ejecución
        ├── model/
        │   ├── Producto.java        # Clase abstracta base
        │   ├── ProductoFisico.java  # Subclase con atributos de envío/peso
        │   └── ProductoDigital.java # Subclase con atributos de descarga/licencia
        └── service/
            └── CarritoCompras.java  # Lógica de gestión de carrito y transacciones
