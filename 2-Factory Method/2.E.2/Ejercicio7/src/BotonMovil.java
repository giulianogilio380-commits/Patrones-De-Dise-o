public class BotonMovil implements Boton {
    @Override
    public void renderizar() {
        System.out.println("Boton movil: ancho adaptable, alto 48 px.");
    }

    @Override
    public void pulsar() {
        System.out.println("Toque recibido en el boton movil.");
    }
}
