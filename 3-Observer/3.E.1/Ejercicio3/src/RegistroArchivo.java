import java.io.FileWriter;
import java.io.IOException;

public class RegistroArchivo implements ObservadorAuditoria {
    @Override
    public void registrar(String mensaje) {
        try (FileWriter archivo = new FileWriter("auditoria.txt", true)) {
            archivo.write(mensaje + System.lineSeparator());
            System.out.println("[ARCHIVO] Registro guardado.");
        } catch (IOException e) {
            System.out.println("No se pudo escribir el archivo: " + e.getMessage());
        }
    }
}
