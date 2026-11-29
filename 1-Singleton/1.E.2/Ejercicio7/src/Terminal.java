public class Terminal {
    private final String nombre;
    public Terminal(String nombre) {
        this.nombre = nombre;
    }
    public void solicitar() {
        int n = GeneradorTurnos.getInstancia().generar(nombre);
        System.out.println(nombre + " recibió el número " + n);
    }
}
