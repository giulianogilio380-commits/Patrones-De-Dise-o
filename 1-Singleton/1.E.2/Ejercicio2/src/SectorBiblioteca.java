public class SectorBiblioteca {
    private final String nombre;
    public SectorBiblioteca(String nombre) {
        this.nombre = nombre;
    }
    public void registrar(String descripcion) {
        RegistroActividades.getInstancia().registrar(nombre, descripcion);
    }
}
