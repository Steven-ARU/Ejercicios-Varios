package netflix.modelo;

public class Serie extends Contenido {
    private int temporadas;
    private int capitulosPorTemporada;
    private int minutosPorCapitulo;

    public Serie(int id, String titulo, String genero, int anio, String clasificacion,
                 int temporadas, int capitulosPorTemporada, int minutosPorCapitulo) {
        super(id, titulo, genero, anio, clasificacion);
        this.temporadas = temporadas;
        this.capitulosPorTemporada = capitulosPorTemporada;
        this.minutosPorCapitulo = minutosPorCapitulo;
    }

    public int getTemporadas() { return temporadas; }
    public int getCapitulosPorTemporada() { return capitulosPorTemporada; }
    public int getMinutosPorCapitulo() { return minutosPorCapitulo; }

    @Override
    public String getCategoria() { return "Serie"; }

    @Override
    public int duracionTotalMinutos() {
        return temporadas * capitulosPorTemporada * minutosPorCapitulo;
    }
}
