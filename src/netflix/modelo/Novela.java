package netflix.modelo;

public class Novela extends Contenido {
    private int capitulos;
    private int minutosPorCapitulo;

    public Novela(int id, String titulo, String genero, int anio, String clasificacion,
                  int capitulos, int minutosPorCapitulo) {
        super(id, titulo, genero, anio, clasificacion);
        this.capitulos = capitulos;
        this.minutosPorCapitulo = minutosPorCapitulo;
    }

    public int getCapitulos() { return capitulos; }
    public int getMinutosPorCapitulo() { return minutosPorCapitulo; }

    @Override
    public String getCategoria() { return "Novela"; }

    @Override
    public int duracionTotalMinutos() {
        return capitulos * minutosPorCapitulo;
    }
}
