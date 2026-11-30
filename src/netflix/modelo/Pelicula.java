package netflix.modelo;

public class Pelicula extends Contenido {
    private int duracionMinutos;

    public Pelicula(int id, String titulo, String genero, int anio, String clasificacion, int duracionMinutos) {
        super(id, titulo, genero, anio, clasificacion);
        this.duracionMinutos = duracionMinutos;
    }

    public int getDuracionMinutos() { return duracionMinutos; }

    @Override
    public String getCategoria() { return "Película"; }

    @Override
    public int duracionTotalMinutos() { return duracionMinutos; }
}
