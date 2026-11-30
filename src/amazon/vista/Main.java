package amazon.vista;

import java.time.LocalDate;
import amazon.modelo.Bodega;
import amazon.modelo.Cliente;
import amazon.modelo.Pedido;
import amazon.modelo.Producto;
import amazon.modelo.Vendedor;

public class Main {
    public static void main(String[] args) {
        // OBJETOS (según el diagrama de objetos)
        Cliente juan = new Cliente(1, "Juan Mora", "juan@gmail.com", "");
        Pedido pedido1 = new Pedido(100, LocalDate.of(2026, 11, 3), "En camino", 0);
        Vendedor tecnoshop = new Vendedor(1, "TecnoShop", 15);
        Producto teclado = new Producto(1, "Teclado", 40.00, 20);
        Bodega bodega1 = new Bodega(1, "Bodega 1", "Miami");

        System.out.println("=== Stock inicial ===");
        System.out.println(teclado);

        System.out.println("\n=== Vendedor publica producto ===");
        tecnoshop.publicarProducto(teclado);

        System.out.println("\n=== Cliente hace pedido ===");
        juan.hacerPedido(pedido1, teclado, 1);
        System.out.println(pedido1);

        System.out.println("\n=== Se cobra el pedido ===");
        pedido1.cobrar();
        System.out.println(pedido1);

        System.out.println("\n=== Bodega guarda y envía mercadería ===");
        bodega1.guardarEnviar(teclado, 5);

        System.out.println("\n=== Stock final ===");
        System.out.println(teclado);
    }
}
