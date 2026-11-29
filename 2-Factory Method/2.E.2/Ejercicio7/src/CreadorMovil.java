public class CreadorMovil extends CreadorInterfaz {
    @Override
    public Boton crearBoton() {
        return new BotonMovil();
    }

    @Override
    public Etiqueta crearEtiqueta() {
        return new EtiquetaMovil();
    }
}
