package aguaenergia.modelo;

public class Titular {

    public enum Tipo { HOGAR, NEGOCIO, INDUSTRIA }

    private String nombreCompleto;
    private Tipo tipo;
    private boolean prioritario; // tercera edad o discapacidad
    private String ruc;
    private String razonSocial;

    public Titular(String nombreCompleto, Tipo tipo, boolean prioritario, String ruc, String razonSocial) {
        this.nombreCompleto = nombreCompleto;
        this.tipo = tipo;
        this.prioritario = prioritario;
        this.ruc = ruc;
        this.razonSocial = razonSocial;
    }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public Tipo getTipo() { return tipo; }
    public void setTipo(Tipo tipo) { this.tipo = tipo; }

    public boolean isPrioritario() { return prioritario; }
    public void setPrioritario(boolean prioritario) { this.prioritario = prioritario; }

    public String getRuc() { return ruc; }
    public void setRuc(String ruc) { this.ruc = ruc; }

    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }

    // Los negocios e industrias deben registrar RUC (13 dígitos) y razón social
    public boolean registroValido() {
        if (tipo == Tipo.HOGAR) {
            return true;
        }
        return ruc != null && ruc.matches("\\d{13}")
                && razonSocial != null && !razonSocial.isBlank();
    }

    @Override
    public String toString() {
        return "Titular{nombre=" + nombreCompleto + ", tipo=" + tipo + ", prioritario=" + prioritario
                + ", ruc=" + ruc + ", razonSocial=" + razonSocial + "}";
    }
}
