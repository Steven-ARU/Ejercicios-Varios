package amazon.modelo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Pedido {
    private int numero;
    private LocalDate fecha;
    private String estado;
    private double total;

    public Pedido(int numero, LocalDate fecha, String estado, double total) {
        this.numero = numero;
        this.fecha = fecha;
        this.estado = estado;
        this.total = total;
    }

    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    // Marca el pedido como cobrado
    public void cobrar() {
        this.estado = "Cobrado";
        System.out.println("Pedido " + numero + " cobrado por $" + total);
    }

    @Override
    public String toString() {
        return "Pedido{numero=" + numero + ", fecha=" + fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                + ", estado=" + estado + ", total=" + total + "}";
    }
}
