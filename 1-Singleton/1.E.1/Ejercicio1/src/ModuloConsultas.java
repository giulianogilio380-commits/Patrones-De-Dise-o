public class ModuloConsultas {
    public void mostrar() {
        ConfiguracionBiblioteca configuracion = ConfiguracionBiblioteca.getInstancia();
        System.out.println("Consultas: " + configuracion.getNombre()
                + " | devolución " + configuracion.getPlazoDevolucion() + " días");
    }
}
