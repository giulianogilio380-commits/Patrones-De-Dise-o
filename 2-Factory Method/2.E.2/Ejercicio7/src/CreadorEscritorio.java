public class CreadorEscritorio extends CreadorInterfaz {
    @Override
    public Boton crearBoton() {
        return new BotonEscritorio();
    }

    @Override
    public Etiqueta crearEtiqueta() {
        return new EtiquetaEscritorio();
    }
}
