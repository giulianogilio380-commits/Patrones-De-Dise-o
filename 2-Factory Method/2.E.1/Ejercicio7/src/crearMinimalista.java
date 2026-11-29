public class crearMinimalista extends interfazMuestra {
    @Override
    public Componente crearBoton() {
        return new botonMinimalista();
    }

    @Override
    public Componente crearCampoTexto() {
        return new campoMinimalista();
    }
}
