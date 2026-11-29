public class crearOscura extends interfazMuestra {
    @Override
    public Componente crearBoton() {
        return new botonOscuro();
    }

    @Override
    public Componente crearCampoTexto() {
        return new campoOscuro();
    }
}
