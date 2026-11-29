public class CreadorXml extends CreadorImportador {
    @Override
    public Importador crearImportador() {
        return new ImportadorXml();
    }
}
