public class Sector {
    private final String nombre;
    public Sector(String nombre) {
        this.nombre = nombre;
    }
    public void entrada(String codigo, int cantidad) {
        RegistroInsumos.getInstancia().registrar(codigo, "ENTRADA", cantidad, nombre);
    }
    public void salida(String codigo, int cantidad) {
        RegistroInsumos.getInstancia().registrar(codigo, "SALIDA", cantidad, nombre);
    }
}
