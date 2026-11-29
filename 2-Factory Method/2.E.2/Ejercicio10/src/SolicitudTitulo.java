public final class SolicitudTitulo {
    private final String jurisdiccion;
    private final String identificacionTitular;
    private final String nombreTitular;
    private final String direccionInmueble;
    private final String matricula;

    public SolicitudTitulo(String jurisdiccion, String identificacionTitular,
                           String nombreTitular, String direccionInmueble, String matricula) {
        this.jurisdiccion = validarTexto(jurisdiccion, "jurisdiccion", 40);
        this.identificacionTitular = validarTexto(identificacionTitular, "identificacion", 20);
        this.nombreTitular = validarTexto(nombreTitular, "nombre del titular", 100);
        this.direccionInmueble = validarTexto(direccionInmueble, "direccion", 150);
        this.matricula = validarTexto(matricula, "matricula", 40);
    }

    private static String validarTexto(String valor, String campo, int maximo) {
        if (valor == null || valor.isBlank() || valor.length() > maximo) {
            throw new IllegalArgumentException("Dato obligatorio o demasiado extenso: " + campo);
        }
        for (int i = 0; i < valor.length(); i++) {
            if (Character.isISOControl(valor.charAt(i))) {
                throw new IllegalArgumentException("El campo " + campo + " contiene caracteres no permitidos.");
            }
        }
        return valor.trim();
    }

    public String getJurisdiccion() { return jurisdiccion; }
    public String getIdentificacionTitular() { return identificacionTitular; }
    public String getNombreTitular() { return nombreTitular; }
    public String getDireccionInmueble() { return direccionInmueble; }
    public String getMatricula() { return matricula; }
}
