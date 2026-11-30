package netflix.vista;

import netflix.modelo.Catalogo;
import netflix.modelo.Contenido;
import netflix.modelo.Documental;
import netflix.modelo.Novela;
import netflix.modelo.Pelicula;
import netflix.modelo.Plan;
import netflix.modelo.Serie;
import netflix.modelo.Usuario;

public class Main {
    public static void main(String[] args) {
        // OBJETOS: planes
        Plan basico = new Plan("Básico", 9.99, 1, "HD");
        Plan estandar = new Plan("Estándar", 15.49, 2, "HD");
        Plan premium = new Plan("Premium", 22.99, 4, "4K");

        // OBJETOS: contenidos de cada categoría
        Contenido peli = new Pelicula(1, "Roma", "Drama", 2018, "+16", 135);
        Contenido serie = new Serie(2, "Stranger Things", "Ciencia ficción", 2016, "+13", 4, 8, 50);
        Contenido novela = new Novela(3, "Yo soy Betty, la fea", "Comedia romántica", 1999, "+13", 335, 42);
        Contenido doc = new Documental(4, "Our Planet", "Naturaleza", 2019, "+7", 350);

        // OBJETOS: catálogo y usuarios
        Catalogo catalogo = new Catalogo();
        catalogo.agregar(peli);
        catalogo.agregar(serie);
        catalogo.agregar(novela);
        catalogo.agregar(doc);

        Usuario ana = new Usuario(1, "Ana López", "ana@mail.com");
        Usuario luis = new Usuario(2, "Luis Torres", "luis@mail.com");

        System.out.println("=== Catálogo por categoría ===");
        for (String cat : new String[]{"Película", "Serie", "Novela", "Documental"}) {
            System.out.println("-- " + cat + "s --");
            for (Contenido c : catalogo.buscarPorCategoria(cat)) {
                System.out.println("   " + c);
            }
        }

        System.out.println("\n=== Planes ===");
        System.out.println(basico);
        System.out.println(estandar);
        System.out.println(premium);

        System.out.println("\n=== Suscripciones ===");
        ana.suscribirse(premium);
        luis.suscribirse(basico);

        System.out.println("\n=== Reproducción ===");
        ana.reproducir(serie);
        ana.reproducir(peli);
        ana.reproducir(novela);
        ana.reproducir(doc);
        luis.reproducir(serie);
        luis.reproducir(peli);       // límite del plan Básico

        System.out.println("\n=== Minutos vistos por Ana ===");
        for (String cat : new String[]{"Película", "Serie", "Novela", "Documental"}) {
            System.out.println(cat + ": " + ana.minutosVistos(cat) + " min");
        }

        System.out.println("\n=== Cancelar y reintentar ===");
        luis.cancelarSuscripcion();
        luis.reproducir(serie);      // sin suscripción
    }
}
