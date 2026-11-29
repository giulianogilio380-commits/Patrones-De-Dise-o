public class compresorTar extends Compresores {
    @Override
    public String comprimir(String nombreArchivo) {
        return "El archivo " + nombreArchivo + " se proceso con formato TAR.";
    }
}
