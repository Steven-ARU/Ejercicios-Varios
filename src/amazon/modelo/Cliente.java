package amazon.modelo;

public class Cliente {
    private int id;
    private String nombre;
    private String correo;
    private String direccion;

    public Cliente(int id, String nombre, String correo, String direccion) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.direccion = direccion;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    // El cliente hace un pedido: descuenta stock y calcula el total
    public boolean hacerPedido(Pedido pedido, Producto producto, int cantidad) {
        if (producto.actualizarStock(-cantidad)) {
            pedido.setTotal(producto.getPrecio() * cantidad);
            System.out.println(nombre + " hizo el pedido " + pedido.getNumero());
            return true;
        }
        System.out.println("No se pudo hacer el pedido: stock insuficiente de " + producto.getNombre());
        return false;
    }

    @Override
    public String toString() {
        return "Cliente{id=" + id + ", nombre=" + nombre + ", correo=" + correo + ", direccion=" + direccion + "}";
    }
}
