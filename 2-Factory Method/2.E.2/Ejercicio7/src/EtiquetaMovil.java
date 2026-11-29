public class EtiquetaMovil implements Etiqueta {
    @Override
    public void renderizar() {
        System.out.println("Etiqueta movil: texto adaptable de 14 px.");
    }

    @Override
    public void seleccionar() {
        System.out.println("Etiqueta movil seleccionada.");
    }
}
