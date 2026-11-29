public class Main {
    public static void main(String[] args) {
        ServicioImportacion csv = new ServicioImportacion(new CreadorCsv());
        csv.procesar("nombre,edad\nAna,20\nLuis,22");

        System.out.println();

        ServicioImportacion xml = new ServicioImportacion(new CreadorXml());
        xml.procesar("<personas><persona>Ana</persona><persona>Luis</persona></personas>");

        System.out.println();

        ServicioImportacion json = new ServicioImportacion(new CreadorJson());
        json.procesar("[\"Ana\", \"Luis\"]");
    }
}
