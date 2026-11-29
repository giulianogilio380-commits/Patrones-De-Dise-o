public class crearCoap extends conectorMuestra {
    @Override
    public Conectores crearConector(Configuracion configuracion) {
        return new conectorCoap(configuracion);
    }
}
