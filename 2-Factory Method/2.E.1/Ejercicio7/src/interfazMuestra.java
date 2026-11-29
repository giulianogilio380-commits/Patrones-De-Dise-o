public abstract class interfazMuestra {
    public abstract Componente crearBoton();
    public abstract Componente crearCampoTexto();

    public void mostrarInterfaz() {
        Componente boton = crearBoton();
        Componente campo = crearCampoTexto();

        boton.renderizar();
        campo.renderizar();
        boton.interactuar();
        campo.interactuar();
    }
}
