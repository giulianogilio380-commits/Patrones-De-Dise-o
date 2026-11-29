public class CreadorDocumentoEnriquecido extends CreadorDocumento {

    @Override
    public Documento crearDocumento() {
        return new DocumentoEnriquecido();
    }
}
