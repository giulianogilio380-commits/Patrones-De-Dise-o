public class Main {
    public static void main(String[] args) {
        Recepcion recepcion = new Recepcion();
        Consultorio consultorio = new Consultorio();

        recepcion.mostrar();
        ConfiguracionHospital configuracion = ConfiguracionHospital.getInstancia();
        configuracion.setHorario("07:00", "22:00");
        configuracion.setDuracion(20);
        consultorio.mostrar();

        System.out.println("Misma instancia: "
                + (configuracion == ConfiguracionHospital.getInstancia()));
    }
}
