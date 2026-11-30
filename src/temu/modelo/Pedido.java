package temu.modelo;

import java.util.List;

public class Pedido {
    private int numero;
    private String cliente;
    private List<ItemCarrito> items;
    private double total;
    private String estado;

    public Pedido(int numero, String cliente, List<ItemCarrito> items, double total) {
        this.numero = numero;
        this.cliente = cliente;
        this.items = items;
        this.total = total;
        this.estado = "Pendiente de pago";
    }

    public int getNumero() { return numero; }
    public String getCliente() { return cliente; }
    public List<ItemCarrito> getItems() { return items; }
    public double getTotal() { return total; }
    public String getEstado() { return estado; }

    public void pagar() {
        this.estado = "Pagado";
        System.out.println("Pedido " + numero + " pagado por $" + String.format("%.2f", total));
    }

    @Override
    public String toString() {
        return "Pedido{numero=" + numero + ", cliente=" + cliente + ", total=$"
                + String.format("%.2f", total) + ", estado=" + estado + "}";
    }
}
