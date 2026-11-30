package netflix.modelo;

public class Plan {
    private String nombre;
    private double precio;
    private int pantallas;   // personas que pueden ver a la vez
    private String calidad;  // SD, HD o 4K

    public Plan(String nombre, double precio, int pantallas, String calidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.pantallas = pantallas;
        this.calidad = calidad;
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getPantallas() { return pantallas; }
    public String getCalidad() { return calidad; }

    public boolean permiteNuevaPantalla(int pantallasActivas) {
        return pantallasActivas < pantallas;
    }

    @Override
    public String toString() {
        return "Plan " + nombre + " ($" + precio + "/mes, " + pantallas + " pantalla(s), " + calidad + ")";
    }
}
