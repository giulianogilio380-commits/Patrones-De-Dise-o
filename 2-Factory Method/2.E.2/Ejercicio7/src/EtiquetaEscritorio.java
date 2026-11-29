public class EtiquetaEscritorio implements Etiqueta {
    @Override
    public void renderizar() {
        System.out.println("Etiqueta de escritorio: texto de 16 px.");
    }

    @Override
    public void seleccionar() {
        System.out.println("Etiqueta de escritorio seleccionada.");
    }
}
