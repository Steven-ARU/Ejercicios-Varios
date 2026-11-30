package temu.vista;

import temu.modelo.Cliente;
import temu.modelo.ItemCarrito;
import temu.modelo.Pedido;
import temu.modelo.Producto;

public class Main {
    public static void main(String[] args) {
        // OBJETOS: productos
        Producto audifonos = new Producto(1, "Audífonos", 12.00, 10, 25);
        Producto cargador = new Producto(2, "Cargador USB", 6.50, 3, 0);
        Producto funda = new Producto(3, "Funda celular", 3.00, 50, 10);

        // OBJETOS: clientes
        Cliente maria = new Cliente(1, "María Pérez", "Ibarra, Imbabura");
        Cliente pedro = new Cliente(2, "Pedro Ruiz", "Quito, Pichincha");

        // OBJETO: item de carrito creado directamente
        ItemCarrito itemEjemplo = new ItemCarrito(funda, 2);

        System.out.println("=== Productos ===");
        System.out.println(audifonos);
        System.out.println(cargador);
        System.out.println(funda);
        System.out.println("Item de ejemplo: " + itemEjemplo);

        System.out.println("\n=== Carritos ===");
        maria.agregarAlCarrito(audifonos, 2);
        maria.agregarAlCarrito(funda, 3);
        maria.agregarAlCarrito(funda, 2);      // se suma: queda 5 fundas
        pedro.agregarAlCarrito(cargador, 5);   // solo hay 3: rechazado
        pedro.agregarAlCarrito(funda, 1);

        System.out.println("\n=== Pedido de María ===");
        Pedido p1 = maria.realizarPedido(1001);
        if (p1 != null) {
            System.out.println(p1);
            p1.pagar();
        }

        System.out.println("\n=== Pedido de Pedro ===");
        Pedido p2 = pedro.realizarPedido(1002);
        if (p2 != null) {
            System.out.println(p2);
        }

        System.out.println("\n=== Stock final ===");
        System.out.println(audifonos);
        System.out.println(cargador);
        System.out.println(funda);
    }
}
