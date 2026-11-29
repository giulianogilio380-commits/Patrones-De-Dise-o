public class Recepcion {
    public void mostrar() {
        ConfiguracionHospital configuracion = ConfiguracionHospital.getInstancia();
        System.out.println("Recepción: " + configuracion.getNombre()
                + " | " + configuracion.getHorario());
    }
}
