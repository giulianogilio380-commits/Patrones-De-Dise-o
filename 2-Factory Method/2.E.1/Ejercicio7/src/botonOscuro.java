public class botonOscuro extends Componente {
    @Override
    public void renderizar() {
        System.out.println("Renderizando boton con tema oscuro de escritorio.");
    }

    @Override
    public void interactuar() {
        System.out.println("Boton oscuro: se recibio una pulsacion.");
    }
}
