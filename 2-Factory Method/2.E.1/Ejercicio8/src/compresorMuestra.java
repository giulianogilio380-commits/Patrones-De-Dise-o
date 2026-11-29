public abstract class compresorMuestra {
    public abstract Compresores crearCompresor();

    public String comprimirArchivo(String nombreArchivo) {
        if (nombreArchivo == null || nombreArchivo.isBlank()) {
            throw new IllegalArgumentException("Debe indicar el nombre del archivo.");
        }

        Compresores compresor = crearCompresor();
        return compresor.comprimir(nombreArchivo);
    }
}
