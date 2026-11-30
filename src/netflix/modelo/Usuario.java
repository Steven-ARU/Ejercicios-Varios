package netflix.modelo;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private int id;
    private String nombre;
    private String correo;
    private Plan plan;
    private boolean suscripcionActiva;
    private int pantallasActivas;
    private List<Contenido> historial = new ArrayList<>();

    public Usuario(int id, String nombre, String correo) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public Plan getPlan() { return plan; }
    public boolean isSuscripcionActiva() { return suscripcionActiva; }
    public int getPantallasActivas() { return pantallasActivas; }
    public List<Contenido> getHistorial() { return historial; }

    public void suscribirse(Plan plan) {
        this.plan = plan;
        this.suscripcionActiva = true;
        System.out.println(nombre + " se suscribió al plan " + plan.getNombre());
    }

    public void cancelarSuscripcion() {
        this.suscripcionActiva = false;
        this.pantallasActivas = 0;
        System.out.println(nombre + " canceló su suscripción");
    }

    public boolean reproducir(Contenido contenido) {
        if (!suscripcionActiva) {
            System.out.println("Suscripción inactiva: no puede ver " + contenido.getTitulo());
            return false;
        }
        if (!plan.permiteNuevaPantalla(pantallasActivas)) {
            System.out.println("Límite de pantallas del plan " + plan.getNombre() + " alcanzado");
            return false;
        }
        pantallasActivas++;
        historial.add(contenido);
        System.out.println(nombre + " reproduce " + contenido.getTitulo() + " en " + plan.getCalidad());
        return true;
    }

    public void detenerReproduccion() {
        if (pantallasActivas > 0) {
            pantallasActivas--;
        }
    }

    // Suma los minutos vistos de una categoría en el historial
    public int minutosVistos(String categoria) {
        int total = 0;
        for (Contenido c : historial) {
            if (c.getCategoria().equalsIgnoreCase(categoria)) {
                total += c.duracionTotalMinutos();
            }
        }
        return total;
    }

    @Override
    public String toString() {
        return "Usuario{id=" + id + ", nombre=" + nombre + ", correo=" + correo
                + ", suscripcion=" + (suscripcionActiva ? "activa" : "inactiva") + "}";
    }
}
