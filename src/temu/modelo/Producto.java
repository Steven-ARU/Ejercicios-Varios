package temu.modelo;

public class Producto {
    private int id;
    private String nombre;
    private double precio;
    private int stock;
    private double descuento; // porcentaje, 0 a 100

    public Producto(int id, String nombre, double precio, int stock, double descuento) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.descuento = descuento;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }
    public double getDescuento() { return descuento; }

    public void setDescuento(double descuento) {
        if (descuento >= 0 && descuento <= 100) {
            this.descuento = descuento;
        } else {
            System.out.println("El descuento debe estar entre 0 y 100");
        }
    }

    // Precio con el descuento aplicado
    public double precioFinal() {
        return precio * (1 - descuento / 100);
    }

    // Descuenta stock si hay suficiente
    public boolean reducirStock(int cantidad) {
        if (stock >= cantidad) {
            stock -= cantidad;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Producto{id=" + id + ", nombre=" + nombre + ", precio=$" + precio
                + ", descuento=" + descuento + "%, precioFinal=$" + String.format("%.2f", precioFinal())
                + ", stock=" + stock + "}";
    }
}
