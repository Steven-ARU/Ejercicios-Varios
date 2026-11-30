package aguaenergia.modelo;

public class PuntoSuministro {
    private String numeroMedidor;
    private String direccion;
    private Titular titular;
    private int lecturaAnterior;
    private int lecturaActual;
    private boolean activo;
    private double potenciaContratada; // solo industrias (kW)
    private double demandaMaxima;      // solo industrias (kW)
    private double factorPotencia;     // solo industrias

    public PuntoSuministro(String numeroMedidor, String direccion, Titular titular,
                           int lecturaAnterior, int lecturaActual, boolean activo,
                           double potenciaContratada, double demandaMaxima, double factorPotencia) {
        this.numeroMedidor = numeroMedidor;
        this.direccion = direccion;
        this.titular = titular;
        this.lecturaAnterior = lecturaAnterior;
        this.lecturaActual = lecturaActual;
        this.activo = activo;
        this.potenciaContratada = potenciaContratada;
        this.demandaMaxima = demandaMaxima;
        this.factorPotencia = factorPotencia;
    }

    public String getNumeroMedidor() { return numeroMedidor; }
    public void setNumeroMedidor(String numeroMedidor) { this.numeroMedidor = numeroMedidor; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public Titular getTitular() { return titular; }
    public void setTitular(Titular titular) { this.titular = titular; }

    public int getLecturaAnterior() { return lecturaAnterior; }
    public void setLecturaAnterior(int lecturaAnterior) { this.lecturaAnterior = lecturaAnterior; }

    public int getLecturaActual() { return lecturaActual; }
    public void setLecturaActual(int lecturaActual) { this.lecturaActual = lecturaActual; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    public double getPotenciaContratada() { return potenciaContratada; }
    public void setPotenciaContratada(double potenciaContratada) { this.potenciaContratada = potenciaContratada; }

    public double getDemandaMaxima() { return demandaMaxima; }
    public void setDemandaMaxima(double demandaMaxima) { this.demandaMaxima = demandaMaxima; }

    public double getFactorPotencia() { return factorPotencia; }
    public void setFactorPotencia(double factorPotencia) { this.factorPotencia = factorPotencia; }

    @Override
    public String toString() {
        return "PuntoSuministro{medidor=" + numeroMedidor + ", direccion=" + direccion
                + ", titular=" + titular.getNombreCompleto() + ", activo=" + activo + "}";
    }
}
