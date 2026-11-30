package aguaenergia.vista;

import aguaenergia.modelo.DocumentoCobro;
import aguaenergia.modelo.Facturador;
import aguaenergia.modelo.PuntoSuministro;
import aguaenergia.modelo.Titular;

public class Main {
    public static void main(String[] args) {
        // OBJETOS
        Facturador facturador = new Facturador();

        Titular hogarPrioritario = new Titular("Carmen Olmedo", Titular.Tipo.HOGAR, true, "", "");
        Titular hogar = new Titular("Luis Andrade", Titular.Tipo.HOGAR, false, "", "");
        Titular negocio = new Titular("Pedro Salazar", Titular.Tipo.NEGOCIO, false,
                "1790012345001", "Tienda El Sol");
        Titular industria = new Titular("Ana Vera", Titular.Tipo.INDUSTRIA, false,
                "1791234567001", "Planta Procesadora Andina");

        PuntoSuministro p1 = new PuntoSuministro("MED-001", "Av. Atahualpa 12", hogarPrioritario,
                100, 140, true, 0, 0, 0);
        PuntoSuministro p2 = new PuntoSuministro("MED-002", "Calle Sucre 5", hogar,
                200, 260, true, 0, 0, 0);
        PuntoSuministro p3 = new PuntoSuministro("MED-003", "Av. Mariscal 88", negocio,
                500, 560, true, 0, 0, 0);
        PuntoSuministro p4 = new PuntoSuministro("MED-004", "Parque Industrial", industria,
                1000, 1400, true, 100, 120, 0.90);
        PuntoSuministro p5 = new PuntoSuministro("MED-005", "Calle Bolívar 9", hogar,
                300, 320, false, 0, 0, 0);

        PuntoSuministro[] puntos = {p1, p2, p3, p4, p5};

        // Generar documentos de cobro
        for (PuntoSuministro p : puntos) {
            System.out.println("\n" + p);
            DocumentoCobro doc = facturador.generarDocumento(p);
            if (doc != null) {
                System.out.println(doc);
            }
        }
    }
}
