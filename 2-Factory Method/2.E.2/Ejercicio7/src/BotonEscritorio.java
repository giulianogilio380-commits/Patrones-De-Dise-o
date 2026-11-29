public class BotonEscritorio implements Boton {
    @Override
    public void renderizar() {
        System.out.println("Boton de escritorio: ancho 160 px, alto 42 px.");
    }

    @Override
    public void pulsar() {
        System.out.println("Click recibido en el boton de escritorio.");
    }
}
