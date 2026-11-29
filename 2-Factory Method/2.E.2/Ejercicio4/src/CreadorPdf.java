public class CreadorPdf extends CreadorComprobante {
    @Override
    public GeneradorComprobante crearGenerador() {
        return new GeneradorPdf();
    }
}
