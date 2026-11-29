public class GestorTemas {
    public enum Tema {
        CLARO, OSCURO
    }
    private static final GestorTemas INSTANCIA = new GestorTemas();
    private Tema tema = Tema.CLARO;
    private String fondo = "#FFFFFF", texto = "#000000";
    private GestorTemas() {
    }
    public static GestorTemas getInstancia() {
        return INSTANCIA;
    }
    public synchronized void cambiarTema(Tema nuevo) {
        tema = nuevo;
        if (nuevo == Tema.CLARO) {
            fondo = "#FFFFFF";
            texto = "#000000";
        }else {
            fondo = "#202020";
            texto = "#FFFFFF";
        }
    }
    public synchronized Tema getTema() {
        return tema;
    }
    public synchronized String getFondo() {
        return fondo;
    }
    public synchronized String getColorTexto() {
        return texto;
    }
}
