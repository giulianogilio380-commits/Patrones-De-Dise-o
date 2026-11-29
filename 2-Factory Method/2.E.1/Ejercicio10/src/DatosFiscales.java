public class DatosFiscales {
    private final String pais;
    private final String identificacionFiscal;
    private final String nombreEmisor;
    private final String destinatario;
    private final double monto;

    public DatosFiscales(String pais, String identificacionFiscal, String nombreEmisor,
                         String destinatario, double monto) {
        this.pais = validarTexto(pais, "pais");
        this.identificacionFiscal = validarTexto(identificacionFiscal, "identificacion fiscal");
        this.nombreEmisor = validarTexto(nombreEmisor, "nombre del emisor");
        this.destinatario = validarTexto(destinatario, "destinatario");

        if (!Double.isFinite(monto) || monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser positivo y valido.");
        }
        this.monto = monto;
    }

    private String validarTexto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("Falta el dato obligatorio: " + campo);
        }
        return valor.trim();
    }

    public String getPais() { return pais; }
    public String getIdentificacionFiscal() { return identificacionFiscal; }
    public String getNombreEmisor() { return nombreEmisor; }
    public String getDestinatario() { return destinatario; }
    public double getMonto() { return monto; }
}
