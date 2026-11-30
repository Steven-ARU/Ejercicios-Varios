package aguaenergia.modelo;

public class Facturador {

    // Parámetros (valores de ejemplo, ajustables)
    private static final int LIMITE_BASICO = 50;            // unidades con subsidio
    private static final double FACTOR_POTENCIA_MINIMO = 0.92;
    private static final double PORCENTAJE_MULTA = 0.20;

    private int siguienteNumero = 1;

    // Genera el documento de cobro de un punto de suministro activo
    public DocumentoCobro generarDocumento(PuntoSuministro p) {
        if (!p.isActivo()) {
            System.out.println("Medidor " + p.getNumeroMedidor() + " inactivo: no se factura");
            return null;
        }
        Titular t = p.getTitular();
        if (!t.registroValido()) {
            System.out.println("Registro incompleto (RUC/razón social) de " + t.getNombreCompleto());
            return null;
        }
        int consumo = p.getLecturaActual() - p.getLecturaAnterior();
        if (consumo < 0) {
            System.out.println("Lectura actual menor a la anterior en medidor " + p.getNumeroMedidor());
            return null;
        }

        double valor = 0;
        double subsidio = 0;
        double cargoFijo = 0;
        double multa = 0;

        switch (t.getTipo()) {
            case HOGAR:
                valor = calcularTramos(consumo);
                // Prioritarios dentro del límite básico reciben subsidio estatal
                if (t.isPrioritario() && consumo <= LIMITE_BASICO) {
                    subsidio = valor;
                }
                break;

            case NEGOCIO:
                // Tarifa plana más alta por unidad, sin subsidio, más cargo fijo de recolección
                valor = consumo * 0.40;
                cargoFijo = 3.00;
                break;

            case INDUSTRIA:
                // Consumo base + cobro por potencia contratada
                valor = consumo * 0.25 + p.getPotenciaContratada() * 2.00;
                // Multa automática si supera la demanda máxima o baja el factor de potencia
                if (p.getDemandaMaxima() > p.getPotenciaContratada()
                        || p.getFactorPotencia() < FACTOR_POTENCIA_MINIMO) {
                    multa = valor * PORCENTAJE_MULTA;
                }
                break;
        }

        return new DocumentoCobro(siguienteNumero++, p.getNumeroMedidor(), t.getNombreCompleto(),
                consumo, valor, subsidio, cargoFijo, multa);
    }

    // Cobro por tramos progresivos: 0-50 a $0.10, 51-100 a $0.20, más de 100 a $0.35
    private double calcularTramos(int consumo) {
        double total = 0;
        int restante = consumo;

        int t1 = Math.min(restante, 50);
        total += t1 * 0.10;
        restante -= t1;

        int t2 = Math.min(restante, 50);
        total += t2 * 0.20;
        restante -= t2;

        total += restante * 0.35;
        return total;
    }
}
