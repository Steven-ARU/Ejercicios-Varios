package tuti.modelo;

public class Proveedor {
    private int id;
    private String empresa;
    private String telefono;

    public Proveedor(int id, String empresa, String telefono) {
        this.id = id;
        this.empresa = empresa;
        this.telefono = telefono;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getEmpresa() { return empresa; }
    public void setEmpresa(String empresa) { this.empresa = empresa; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    // El proveedor entrega mercadería a la tienda
    public void entregarMercaderia(Tienda tienda, Producto producto, int cantidad) {
        System.out.println(empresa + " entrega mercadería a " + tienda.getNombre());
        tienda.recibirMercaderia(producto, cantidad);
    }

    @Override
    public String toString() {
        return "Proveedor{id=" + id + ", empresa=" + empresa + ", telefono=" + telefono + "}";
    }
}
