import java.util.List;

public class Main {
    public static void main(String[] args) {
        SectorBiblioteca prestamos = new SectorBiblioteca("Préstamos");
        SectorBiblioteca devoluciones = new SectorBiblioteca("Devoluciones");
        SectorBiblioteca atencion = new SectorBiblioteca("Atención");

        prestamos.registrar("Préstamo del libro L01");
        devoluciones.registrar("Devolución del libro L01");
        atencion.registrar("Alta de socio");

        RegistroActividades registro = RegistroActividades.getInstancia();
        List<Actividad> actividades = registro.getHistorial();
        for (Actividad actividad : actividades) {
            System.out.println(actividad);
        }

        System.out.println("Solo préstamos: " + registro.filtrarPorSector("Préstamos"));
        System.out.println("Total: " + registro.cantidad());
    }
}
