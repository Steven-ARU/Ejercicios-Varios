package netflix.modelo;

public class Documental extends Contenido {
    private int duracionMinutos;

    public Documental(int id, String titulo, String genero, int anio, String clasificacion, int duracionMinutos) {
        super(id, titulo, genero, anio, clasificacion);
        this.duracionMinutos = duracionMinutos;
    }

    public int getDuracionMinutos() { return duracionMinutos; }

    @Override
    public String getCategoria() { return "Documental"; }

    @Override
    public int duracionTotalMinutos() { return duracionMinutos; }
}
