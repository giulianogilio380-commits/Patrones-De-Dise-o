public class CreadorTituloArgentina extends CreadorTitulo {
    @Override
    protected void validarJurisdiccion(SolicitudTitulo solicitud) {
        if (!"Argentina".equalsIgnoreCase(solicitud.getJurisdiccion())) {
            throw new IllegalArgumentException("Este creador emite titulos para Argentina.");
        }
        if (!solicitud.getIdentificacionTitular().matches("\\d{7,8}")) {
            throw new IllegalArgumentException("El DNI debe contener 7 u 8 digitos.");
        }
        if (!solicitud.getMatricula().matches("[A-Za-z0-9-]{3,40}")) {
            throw new IllegalArgumentException("La matricula argentina no tiene un formato valido.");
        }
    }

    @Override
    protected Titulo crearTitulo(String codigo, String contenido, String firma) {
        return new TituloArgentina(codigo, contenido, firma);
    }
}
