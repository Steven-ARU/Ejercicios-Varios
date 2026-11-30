package tuti.modelo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Venta {
    private int numero;
    private LocalDate fecha;
    private double total;

    public Venta(int numero, LocalDate fecha, double total) {
        this.numero = numero;
        this.fecha = fecha;
        this.total = total;
    }

    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    // Suma los precios de los productos vendidos y guarda el total
    public double calcularTotal(Producto... productos) {
        double suma = 0;
        for (Producto p : productos) {
            suma += p.getPrecio();
        }
        this.total = suma;
        return total;
    }

    @Override
    public String toString() {
        return "Venta{numero=" + numero + ", fecha=" + fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                + ", total=" + total + "}";
    }
}
