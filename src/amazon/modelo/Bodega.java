package amazon.modelo;

public class Bodega {
    private int id;
    private String nombre;
    private String ciudad;

    public Bodega(int id, String nombre, String ciudad) {
        this.id = id;
        this.nombre = nombre;
        this.ciudad = ciudad;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    // La bodega guarda mercadería y la envía: suma al stock
    public void guardarEnviar(Producto producto, int cantidad) {
        producto.actualizarStock(cantidad);
        System.out.println(nombre + " (" + ciudad + ") guardó y envió " + cantidad + " unidades de " + producto.getNombre());
    }

    @Override
    public String toString() {
        return "Bodega{id=" + id + ", nombre=" + nombre + ", ciudad=" + ciudad + "}";
    }
}
