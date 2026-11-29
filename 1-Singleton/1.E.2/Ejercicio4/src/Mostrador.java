public class Mostrador {
    private final String nombre;
    public Mostrador(String nombre) {
        this.nombre = nombre;
    }
    public void prestar(String ejemplar, String socio) {
        System.out.println(nombre + ": ");
        AdministradorPrestamos.getInstancia().prestar(ejemplar, socio);
    }
    public void devolver(String ejemplar) {
        AdministradorPrestamos.getInstancia().devolver(ejemplar);
    }
}
