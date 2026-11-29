public abstract class CreadorDocumento {

    // Metodo de fabrica
    public abstract Documento crearDocumento();

    public void abrirDocumento() {
        Documento documento = crearDocumento();
        documento.abrir();
    }
}
