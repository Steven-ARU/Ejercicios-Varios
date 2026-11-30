package netflix.modelo;

import java.util.ArrayList;
import java.util.List;

public class Catalogo {
    private List<Contenido> contenidos = new ArrayList<>();

    public void agregar(Contenido contenido) {
        contenidos.add(contenido);
    }

    public List<Contenido> getContenidos() { return contenidos; }

    // Filtra el catálogo por categoría (Película, Serie, Novela, Documental)
    public List<Contenido> buscarPorCategoria(String categoria) {
        List<Contenido> resultado = new ArrayList<>();
        for (Contenido c : contenidos) {
            if (c.getCategoria().equalsIgnoreCase(categoria)) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    public Contenido buscarPorId(int id) {
        for (Contenido c : contenidos) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }
}
