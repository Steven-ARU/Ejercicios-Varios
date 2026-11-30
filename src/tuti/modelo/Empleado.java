package tuti.modelo;

public class Empleado {
    private int id;
    private String nombre;
    private String cargo;

    public Empleado(int id, String nombre, String cargo) {
        this.id = id;
        this.nombre = nombre;
        this.cargo = cargo;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

    // El empleado atiende al cliente y procesa la compra
    public boolean atenderCliente(Cliente cliente, Producto producto, int cantidad) {
        System.out.println(nombre + " (" + cargo + ") atiende a " + cliente.getNombre());
        return cliente.comprar(producto, cantidad);
    }

    @Override
    public String toString() {
        return "Empleado{id=" + id + ", nombre=" + nombre + ", cargo=" + cargo + "}";
    }
}
