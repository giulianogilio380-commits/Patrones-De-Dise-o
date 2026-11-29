public class Main {
    public static void main(String[] args) {
        Mostrador primero = new Mostrador("Mostrador 1");
        Mostrador segundo = new Mostrador("Mostrador 2");

        primero.prestar("EJ-01", "Socio Ana");
        try {
            segundo.prestar("EJ-01", "Socio Luis");
        } catch (Exception e) {
            System.out.println("Rechazado: " + e.getMessage());
        }

        System.out.println("Activos de Ana: "
                + AdministradorPrestamos.getInstancia().porSocio("Socio Ana"));
        segundo.devolver("EJ-01");
    }
}
