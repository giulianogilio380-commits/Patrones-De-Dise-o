public class Vista {
    private final String nombre;

    public Vista(String nombre) {
        this.nombre = nombre;
    }

    public void mostrar() {
        GestorTemas gestor = GestorTemas.getInstancia();
        System.out.println(nombre + " | Tema: " + gestor.getTema()
                + " | Fondo: " + gestor.getFondo()
                + " | Texto: " + gestor.getColorTexto());
    }
}
