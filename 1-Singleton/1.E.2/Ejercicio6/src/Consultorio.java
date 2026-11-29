public class Consultorio {
    public void mostrar() {
        ConfiguracionHospital configuracion = ConfiguracionHospital.getInstancia();
        System.out.println("Consultorio: " + configuracion.getNombre()
                + " | turnos de " + configuracion.getDuracion() + " min");
    }
}
