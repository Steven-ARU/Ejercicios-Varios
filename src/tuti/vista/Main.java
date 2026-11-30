package tuti.vista;

import java.time.LocalDate;
import tuti.modelo.Cliente;
import tuti.modelo.Empleado;
import tuti.modelo.Producto;
import tuti.modelo.Proveedor;
import tuti.modelo.Tienda;
import tuti.modelo.Venta;

public class Main {
    public static void main(String[] args) {
        // OBJETOS (según el diagrama de objetos)
        Cliente maria = new Cliente(1, "María Pérez", "1000000001");
        Tienda tienda = new Tienda(1, "Tuti Centro", "Calle Bolívar y Sucre");
        Empleado rosa = new Empleado(1, "Rosa Ruiz", "Cajera");
        Proveedor distribuidora = new Proveedor(1, "Distribuidora Andina", "0990000000");
        Producto arroz = new Producto(1, "Arroz 1kg", 1.50, 100);
        Producto aceite = new Producto(2, "Aceite 1L", 2.00, 50);
        Venta venta1 = new Venta(1, LocalDate.of(2026, 11, 3), 0);

        System.out.println("=== Stock inicial ===");
        System.out.println(arroz);
        System.out.println(aceite);

        System.out.println("\n=== Proveedor entrega mercadería ===");
        distribuidora.entregarMercaderia(tienda, arroz, 10);

        System.out.println("\n=== Empleado atiende al cliente ===");
        rosa.atenderCliente(maria, arroz, 1);
        rosa.atenderCliente(maria, aceite, 1);

        System.out.println("\n=== Cálculo de la venta ===");
        System.out.println("Total: " + venta1.calcularTotal(arroz, aceite));
        System.out.println(venta1);

        System.out.println("\n=== Cambio de precio ===");
        aceite.cambiarPrecio(2.50);
        System.out.println(aceite);

        System.out.println("\n=== Stock final ===");
        System.out.println(arroz);
        System.out.println(aceite);
    }
}
