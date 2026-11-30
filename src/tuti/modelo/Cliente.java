package tuti.modelo;

public class Cliente {
    private int id;
    private String nombre;
    private String cedula;

    public Cliente(int id, String nombre, String cedula) {
        this.id = id;
        this.nombre = nombre;
        this.cedula = cedula;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    // Compra un producto: descuenta el stock si hay suficiente
    public boolean comprar(Producto producto, int cantidad) {
        if (producto.getStock() >= cantidad) {
            producto.setStock(producto.getStock() - cantidad);
            return true;
        }
        System.out.println("No hay stock suficiente de " + producto.getNombre());
        return false;
    }

    @Override
    public String toString() {
        return "Cliente{id=" + id + ", nombre=" + nombre + ", cedula=" + cedula + "}";
    }
}
