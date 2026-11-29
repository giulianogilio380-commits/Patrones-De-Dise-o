public class campoOscuro extends Componente {
    @Override
    public void renderizar() {
        System.out.println("Renderizando campo de texto con tema oscuro de escritorio.");
    }

    @Override
    public void interactuar() {
        System.out.println("Campo oscuro: se recibio el texto ingresado.");
    }
}
