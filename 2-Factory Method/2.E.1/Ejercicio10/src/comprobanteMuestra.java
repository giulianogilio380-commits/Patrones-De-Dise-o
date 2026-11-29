import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.Signature;
import java.util.Base64;
import java.util.UUID;

/**
 * CREADOR (abstracto) del patron Factory Method.
 *
 *  - crearComprobante(...)  -> METODO DE FABRICA abstracto: cada creador concreto
 *                              decide y retorna SU producto (Argentina / Chile).
 *  - emitirComprobante(...) -> operacion del creador que usa el metodo de fabrica
 *                              luego de validar la jurisdiccion y firmar.
 *
 * Seguridad multihilo: el unico estado compartido (el par de claves) es final e
 * inmutable; cada firma usa su propio objeto Signature; los productos son inmutables.
 */
public abstract class comprobanteMuestra {
    private final KeyPair claves;

    public comprobanteMuestra() {
        try {
            KeyPairGenerator generador = KeyPairGenerator.getInstance("RSA");
            generador.initialize(2048);
            claves = generador.generateKeyPair();
        } catch (Exception error) {
            throw new IllegalStateException("No se pudieron generar las claves de firma.", error);
        }
    }

    // ===== METODO DE FABRICA =====
    protected abstract Comprobantes crearComprobante(String contenido, String codigo, String sello);

    // ===== Hooks especificos de cada jurisdiccion =====
    protected abstract void validarJurisdiccion(DatosFiscales datos);
    protected abstract String generarContenido(DatosFiscales datos);

    public final Comprobantes emitirComprobante(DatosFiscales datos) {
        if (datos == null) {
            throw new IllegalArgumentException("Los datos fiscales son obligatorios.");
        }

        validarJurisdiccion(datos);                       // no se crea nada si falta algo
        String contenido = generarContenido(datos);
        String codigo = UUID.randomUUID().toString();
        String sello = firmar(contenido + codigo);

        return crearComprobante(contenido, codigo, sello); // el creador concreto elige el producto
    }

    private String firmar(String contenido) {
        try {
            // Objeto Signature nuevo por operacion: no se comparte estado entre hilos.
            Signature firma = Signature.getInstance("SHA256withRSA");
            firma.initSign(claves.getPrivate());
            firma.update(contenido.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(firma.sign());
        } catch (Exception error) {
            throw new IllegalStateException("No se pudo firmar el comprobante.", error);
        }
    }

    protected String escaparXml(String texto) {
        return texto.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }
}
