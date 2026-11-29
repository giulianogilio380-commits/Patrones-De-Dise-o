import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.Signature;
import java.util.Base64;
import java.util.UUID;

public abstract class CreadorTitulo {
    protected abstract void validarJurisdiccion(SolicitudTitulo solicitud);
    protected abstract Titulo crearTitulo(String codigo, String contenido, String firma);

    public final Titulo emitir(SolicitudTitulo solicitud) {
        if (solicitud == null) {
            throw new IllegalArgumentException("La solicitud es obligatoria.");
        }
        validarJurisdiccion(solicitud);
        String codigo = UUID.randomUUID().toString();
        String contenido = construirContenido(solicitud);
        String firma = firmar(contenido + codigo);
        return crearTitulo(codigo, contenido, firma);
    }

    private String construirContenido(SolicitudTitulo solicitud) {
        return "<titulo><titular>" + escaparXml(solicitud.getNombreTitular())
                + "</titular><identificacion>" + escaparXml(solicitud.getIdentificacionTitular())
                + "</identificacion><inmueble>" + escaparXml(solicitud.getDireccionInmueble())
                + "</inmueble><matricula>" + escaparXml(solicitud.getMatricula())
                + "</matricula></titulo>";
    }

    private String escaparXml(String texto) {
        return texto.replace("&", "&amp;").replace("<", "&lt;")
                .replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&apos;");
    }

    private String firmar(String contenido) {
        try {
            Signature firmador = Signature.getInstance("SHA256withRSA");
            firmador.initSign(Claves.PAR.getPrivate());
            firmador.update(contenido.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(firmador.sign());
        } catch (Exception e) {
            throw new IllegalStateException("No se pudo firmar el titulo.", e);
        }
    }

    // Claves compartidas de solo lectura; cada emision crea su propio objeto Signature.
    private static class Claves {
        private static final KeyPair PAR = generar();

        private static KeyPair generar() {
            try {
                KeyPairGenerator generador = KeyPairGenerator.getInstance("RSA");
                generador.initialize(2048);
                return generador.generateKeyPair();
            } catch (Exception e) {
                throw new ExceptionInInitializerError(e);
            }
        }
    }
}
