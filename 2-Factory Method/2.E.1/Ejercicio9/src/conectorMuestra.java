public abstract class conectorMuestra {
    public abstract Conectores crearConector(Configuracion configuracion);

    public Conectores iniciarConector(Configuracion configuracion) {
        try {
            Conectores conector = crearConector(configuracion);
            conector.conectar();
            return conector;
        } catch (RuntimeException error) {
            throw new IllegalStateException("Fallo la creacion o inicializacion del protocolo.", error);
        }
    }
}
