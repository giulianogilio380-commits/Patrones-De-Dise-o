public class VistaReproductor implements ObservadorReproductor {
    private final String nombre;
    public VistaReproductor(String nombre) { this.nombre = nombre; }
    @Override
    public void actualizar(String cancion, String estado) {
        System.out.println(nombre + " | " + cancion + " | " + estado);
    }
}
