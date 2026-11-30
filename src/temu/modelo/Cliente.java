package temu.modelo;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private int id;
    private String nombre;
    private String direccion;
    private List<ItemCarrito> carrito = new ArrayList<>();

    public Cliente(int id, String nombre, String direccion) {
        this.id = id;
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDireccion() { return direccion; }
    public List<ItemCarrito> getCarrito() { return carrito; }

    // Agrega al carrito; si el producto ya está, suma la cantidad (sin pasar el stock)
    public boolean agregarAlCarrito(Producto producto, int cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser mayor a 0");
            return false;
        }
        int yaEnCarrito = 0;
        for (ItemCarrito item : carrito) {
            if (item.getProducto() == producto) {
                yaEnCarrito = item.getCantidad();
            }
        }
        if (producto.getStock() < yaEnCarrito + cantidad) {
            System.out.println("No se puede agregar " + producto.getNombre() + " (stock insuficiente)");
            return false;
        }
        carrito.removeIf(item -> item.getProducto() == producto);
        carrito.add(new ItemCarrito(producto, yaEnCarrito + cantidad));
        return true;
    }

    // Valida todo primero; solo si todo alcanza descuenta stock y crea el pedido
    public Pedido realizarPedido(int numero) {
        if (carrito.isEmpty()) {
            System.out.println("El carrito está vacío");
            return null;
        }
        for (ItemCarrito item : carrito) {
            if (item.getProducto().getStock() < item.getCantidad()) {
                System.out.println("Stock insuficiente de " + item.getProducto().getNombre());
                return null;
            }
        }
        double total = 0;
        for (ItemCarrito item : carrito) {
            item.getProducto().reducirStock(item.getCantidad());
            total += item.subtotal();
        }
        Pedido pedido = new Pedido(numero, nombre, new ArrayList<>(carrito), total);
        carrito.clear();
        System.out.println(nombre + " realizó el pedido " + numero);
        return pedido;
    }

    @Override
    public String toString() {
        return "Cliente{id=" + id + ", nombre=" + nombre + ", direccion=" + direccion + "}";
    }
}
