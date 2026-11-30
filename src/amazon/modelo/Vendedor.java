package amazon.modelo;

public class Vendedor {
    private int id;
    private String nombre;
    private double comision;

    public Vendedor(int id, String nombre, double comision) {
        this.id = id;
        this.nombre = nombre;
        this.comision = comision;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getComision() { return comision; }
    public void setComision(double comision) { this.comision = comision; }

    // El vendedor publica un producto en la plataforma
    public void publicarProducto(Producto producto) {
        System.out.println(nombre + " publicó " + producto.getNombre() + " con stock " + producto.getStock());
    }

    @Override
    public String toString() {
        return "Vendedor{id=" + id + ", nombre=" + nombre + ", comision=" + comision + "}";
    }
}
