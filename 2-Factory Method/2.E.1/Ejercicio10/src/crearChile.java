public class crearChile extends comprobanteMuestra {
    @Override
    protected void validarJurisdiccion(DatosFiscales datos) {
        if (!"Chile".equalsIgnoreCase(datos.getPais())) {
            throw new IllegalArgumentException("Este creador solo emite comprobantes para Chile.");
        }
        if (!datos.getIdentificacionFiscal().matches("\\d{7,8}-[0-9Kk]")) {
            throw new IllegalArgumentException("El RUT debe tener el formato 12345678-9.");
        }
    }

    @Override
    protected String generarContenido(DatosFiscales datos) {
        return "<documento pais=\"Chile\"><emisor>" + escaparXml(datos.getNombreEmisor())
                + "</emisor><receptor>" + escaparXml(datos.getDestinatario())
                + "</receptor><monto>" + datos.getMonto() + "</monto></documento>";
    }

    // METODO DE FABRICA: este creador concreto retorna SU producto.
    @Override
    protected Comprobantes crearComprobante(String contenido, String codigo, String sello) {
        return new comprobanteChile(contenido, codigo, sello);
    }
}
