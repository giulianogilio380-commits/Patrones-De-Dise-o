public class compresorZip extends Compresores {
    @Override
    public String comprimir(String nombreArchivo) {
        return "El archivo " + nombreArchivo + " se proceso con formato ZIP.";
    }
}
