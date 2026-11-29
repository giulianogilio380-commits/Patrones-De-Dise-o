public class CreadorLocal extends CreadorAlmacenamiento {
    private final String carpeta;

    public CreadorLocal(String carpeta) {
        this.carpeta = carpeta;
    }

    @Override
    public Almacenamiento crearAlmacenamiento() {
        try {
            return new AlmacenamientoLocal(carpeta);
        } catch (java.io.IOException e) {
            throw new IllegalStateException("No se pudo preparar el almacenamiento local.", e);
        }
    }
}
