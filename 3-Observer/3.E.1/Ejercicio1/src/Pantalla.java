public class Pantalla implements Observador {
    private final String nombre;
    public Pantalla(String nombre) { this.nombre = nombre; }
    @Override
    public void actualizar(double temperatura) {
        System.out.println(nombre + " muestra: " + temperatura + " °C");
    }
}
