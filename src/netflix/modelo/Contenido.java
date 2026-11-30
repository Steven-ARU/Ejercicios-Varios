package netflix.modelo;

// Clase base abstracta: cada tipo de contenido define su categoría y su duración
public abstract class Contenido {
    private int id;
    private String titulo;
    private String genero;
    private int anio;
    private String clasificacion; // por ejemplo "+13", "+18"

    public Contenido(int id, String titulo, String genero, int anio, String clasificacion) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.anio = anio;
        this.clasificacion = clasificacion;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getGenero() { return genero; }
    public int getAnio() { return anio; }
    public String getClasificacion() { return clasificacion; }

    public abstract String getCategoria();
    public abstract int duracionTotalMinutos();

    @Override
    public String toString() {
        return getCategoria() + " → " + titulo + " (" + anio + ", " + genero + ", " + clasificacion
                + ", " + duracionTotalMinutos() + " min)";
    }
}
