public class crearHttp extends conectorMuestra {
    @Override
    public Conectores crearConector(Configuracion configuracion) {
        return new conectorHttp(configuracion);
    }
}
