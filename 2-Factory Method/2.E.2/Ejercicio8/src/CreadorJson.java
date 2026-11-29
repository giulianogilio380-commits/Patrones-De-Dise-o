public class CreadorJson extends CreadorImportador {
    @Override
    public Importador crearImportador() {
        return new ImportadorJson();
    }
}
