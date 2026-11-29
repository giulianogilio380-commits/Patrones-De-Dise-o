public class CreadorTituloChile extends CreadorTitulo {
    @Override
    protected void validarJurisdiccion(SolicitudTitulo solicitud) {
        if (!"Chile".equalsIgnoreCase(solicitud.getJurisdiccion())) {
            throw new IllegalArgumentException("Este creador emite titulos para Chile.");
        }
        if (!solicitud.getIdentificacionTitular().matches("\\d{7,8}-[0-9Kk]")) {
            throw new IllegalArgumentException("El RUT debe tener el formato 12345678-9.");
        }
        if (!solicitud.getMatricula().matches("CBR-[A-Za-z0-9-]{3,35}")) {
            throw new IllegalArgumentException("La matricula debe identificar al registro CBR.");
        }
    }

    @Override
    protected Titulo crearTitulo(String codigo, String contenido, String firma) {
        return new TituloChile(codigo, contenido, firma);
    }
}
