public class CreadorArchivo extends CreadorAlerta {
    private final String nombreArchivo;

    public CreadorArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public Alerta crearAlerta() {
        return new AlertaArchivo(nombreArchivo);
    }
}
