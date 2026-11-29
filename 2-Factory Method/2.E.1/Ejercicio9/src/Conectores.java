public abstract class Conectores {
    protected final Configuracion configuracion;
    private volatile String estado = "CREADO";

    public Conectores(Configuracion configuracion) {
        if (configuracion == null) {
            throw new IllegalArgumentException("Falta la configuracion del conector.");
        }
        this.configuracion = configuracion;
    }

    protected abstract void validarProtocolo();

    public synchronized void conectar() {
        try {
            validarProtocolo();
            estado = "CONECTADO";
        } catch (RuntimeException error) {
            estado = "ERROR";
            throw new IllegalStateException("No se pudo iniciar el conector.", error);
        }
    }

    public synchronized void desconectar() {
        estado = "DESCONECTADO";
    }

    public String getEstado() {
        return estado;
    }
}
