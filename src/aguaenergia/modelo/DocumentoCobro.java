package aguaenergia.modelo;

public class DocumentoCobro {
    private int numero;
    private String numeroMedidor;
    private String titular;
    private int consumo;
    private double valorConsumo;
    private double subsidio;
    private double cargoFijo;
    private double multa;
    private double total;

    public DocumentoCobro(int numero, String numeroMedidor, String titular, int consumo,
                          double valorConsumo, double subsidio, double cargoFijo, double multa) {
        this.numero = numero;
        this.numeroMedidor = numeroMedidor;
        this.titular = titular;
        this.consumo = consumo;
        this.valorConsumo = valorConsumo;
        this.subsidio = subsidio;
        this.cargoFijo = cargoFijo;
        this.multa = multa;
        this.total = valorConsumo - subsidio + cargoFijo + multa;
    }

    public int getNumero() { return numero; }
    public String getNumeroMedidor() { return numeroMedidor; }
    public String getTitular() { return titular; }
    public int getConsumo() { return consumo; }
    public double getValorConsumo() { return valorConsumo; }
    public double getSubsidio() { return subsidio; }
    public double getCargoFijo() { return cargoFijo; }
    public double getMulta() { return multa; }
    public double getTotal() { return total; }

    @Override
    public String toString() {
        return "---- DOCUMENTO DE COBRO N° " + numero + " ----\n"
                + "Medidor: " + numeroMedidor + "\n"
                + "Titular: " + titular + "\n"
                + "Consumo: " + consumo + " unidades\n"
                + String.format("Valor consumo: $%.2f%n", valorConsumo)
                + String.format("Subsidio estatal: -$%.2f%n", subsidio)
                + String.format("Cargo fijo: $%.2f%n", cargoFijo)
                + String.format("Multa: $%.2f%n", multa)
                + String.format("TOTAL A PAGAR: $%.2f", total);
    }
}
