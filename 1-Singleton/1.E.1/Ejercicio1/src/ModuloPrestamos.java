public class ModuloPrestamos {
    public void mostrar() {
        ConfiguracionBiblioteca configuracion = ConfiguracionBiblioteca.getInstancia();
        System.out.println("Préstamos: " + configuracion.getNombre()
                + " | máximo " + configuracion.getMaximoLibros());
    }
}
