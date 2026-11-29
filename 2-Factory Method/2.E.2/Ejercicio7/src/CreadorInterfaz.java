public abstract class CreadorInterfaz {
    public abstract Boton crearBoton();
    public abstract Etiqueta crearEtiqueta();

    public final void mostrarInterfaz() {
        Boton boton = crearBoton();
        Etiqueta etiqueta = crearEtiqueta();
        boton.renderizar();
        etiqueta.renderizar();
        boton.pulsar();
        etiqueta.seleccionar();
    }
}
