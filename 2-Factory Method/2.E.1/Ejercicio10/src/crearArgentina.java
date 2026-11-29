public class crearArgentina extends comprobanteMuestra {
    @Override
    protected void validarJurisdiccion(DatosFiscales datos) {
        if (!"Argentina".equalsIgnoreCase(datos.getPais())) {
            throw new IllegalArgumentException("Este creador solo emite comprobantes para Argentina.");
        }
        if (!datos.getIdentificacionFiscal().matches("\\d{11}")) {
            throw new IllegalArgumentException("La identificacion fiscal debe tener 11 digitos.");
        }
    }

    @Override
    protected String generarContenido(DatosFiscales datos) {
        return "<factura pais=\"Argentina\"><emisor>" + escaparXml(datos.getNombreEmisor())
                + "</emisor><destinatario>" + escaparXml(datos.getDestinatario())
                + "</destinatario><total>" + datos.getMonto() + "</total></factura>";
    }

    // METODO DE FABRICA: este creador concreto retorna SU producto.
    @Override
    protected Comprobantes crearComprobante(String contenido, String codigo, String sello) {
        return new comprobanteArgentina(contenido, codigo, sello);
    }
}
