public class Main {
    public static void main(String[] args) {
        GestionEmpleados gestion = new GestionEmpleados();
        gestion.suscribir(new RegistroConsola());
        gestion.suscribir(new RegistroArchivo());
        gestion.modificarEmpleado(10, "Lucía Gómez");
    }
}
