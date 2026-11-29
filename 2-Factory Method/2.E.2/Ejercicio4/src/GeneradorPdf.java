import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class GeneradorPdf implements GeneradorComprobante {
    @Override
    public void generar(Venta venta) {
        try {
            Files.write(Path.of("Factura.pdf"), crearDocumento(venta));
            System.out.println("Factura PDF generada: Factura.pdf");
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo generar el PDF.", e);
        }
    }

    // Genera un PDF sencillo de una pagina utilizando solamente Java estandar.
    private byte[] crearDocumento(Venta venta) throws IOException {
        List<String> lineas = new ArrayList<>();
        lineas.add("Factura comercial");
        lineas.add("Producto: " + venta.getDescripcion());
        lineas.add("Cantidad: " + venta.getCantidad());
        lineas.add(String.format(Locale.US, "Precio unitario: $%.2f", venta.getPrecioUnitario()));
        lineas.add(String.format(Locale.US, "Subtotal: $%.2f", venta.getSubtotal()));
        lineas.add(String.format(Locale.US, "Impuesto: $%.2f", venta.getImpuesto()));
        lineas.add(String.format(Locale.US, "TOTAL: $%.2f", venta.getTotal()));

        StringBuilder contenido = new StringBuilder("BT\n/F1 18 Tf\n50 790 Td\n");
        contenido.append("(").append(escapar(lineas.get(0))).append(") Tj\n/F1 12 Tf\n");
        for (int i = 1; i < lineas.size(); i++) {
            contenido.append("0 -30 Td\n(").append(escapar(lineas.get(i))).append(") Tj\n");
        }
        contenido.append("ET\n");
        byte[] datosContenido = contenido.toString().getBytes(StandardCharsets.US_ASCII);

        ByteArrayOutputStream pdf = new ByteArrayOutputStream();
        escribir(pdf, "%PDF-1.4\n");
        List<Integer> posiciones = new ArrayList<>();
        posiciones.add(0);

        posiciones.add(pdf.size());
        escribir(pdf, "1 0 obj\n<< /Type /Catalog /Pages 2 0 R >>\nendobj\n");
        posiciones.add(pdf.size());
        escribir(pdf, "2 0 obj\n<< /Type /Pages /Kids [3 0 R] /Count 1 >>\nendobj\n");
        posiciones.add(pdf.size());
        escribir(pdf, "3 0 obj\n<< /Type /Page /Parent 2 0 R /MediaBox [0 0 595 842] "
                + "/Resources << /Font << /F1 4 0 R >> >> /Contents 5 0 R >>\nendobj\n");
        posiciones.add(pdf.size());
        escribir(pdf, "4 0 obj\n<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica >>\nendobj\n");
        posiciones.add(pdf.size());
        escribir(pdf, "5 0 obj\n<< /Length " + datosContenido.length + " >>\nstream\n");
        pdf.write(datosContenido);
        escribir(pdf, "endstream\nendobj\n");

        int posicionXref = pdf.size();
        escribir(pdf, "xref\n0 6\n0000000000 65535 f \n");
        for (int i = 1; i < posiciones.size(); i++) {
            escribir(pdf, String.format(Locale.ROOT, "%010d 00000 n \n", posiciones.get(i)));
        }
        escribir(pdf, "trailer\n<< /Size 6 /Root 1 0 R >>\nstartxref\n"
                + posicionXref + "\n%%EOF\n");
        return pdf.toByteArray();
    }

    private String escapar(String texto) {
        String ascii = texto.replaceAll("[^\\x20-\\x7E]", "?");
        return ascii.replace("\\", "\\\\").replace("(", "\\(").replace(")", "\\)");
    }

    private void escribir(ByteArrayOutputStream salida, String texto) throws IOException {
        salida.write(texto.getBytes(StandardCharsets.US_ASCII));
    }
}
