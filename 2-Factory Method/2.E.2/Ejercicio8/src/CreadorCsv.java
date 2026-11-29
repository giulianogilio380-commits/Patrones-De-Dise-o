public class CreadorCsv extends CreadorImportador {
    @Override
    public Importador crearImportador() {
        return new ImportadorCsv();
    }
}
