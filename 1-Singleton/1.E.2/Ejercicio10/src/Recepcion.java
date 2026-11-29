import java.util.List;

public class Recepcion {
    public boolean reservar(String paciente, String profesional, String fecha, String hora) {
        return AdministradorTurnos.getInstancia().reservar(paciente, profesional, fecha, hora);
    }

    public boolean cancelar(String profesional, String fecha, String hora) {
        return AdministradorTurnos.getInstancia().cancelar(profesional, fecha, hora);
    }

    public void consultarAgenda() {
        AdministradorTurnos administrador = AdministradorTurnos.getInstancia();
        List<Turno> ocupados = administrador.agenda();

        System.out.println("[Recepción] Turnos asignados: " + ocupados.size()
                + " | Horarios libres: " + administrador.horariosLibres());
        for (Turno turno : ocupados) {
            System.out.println("   " + turno);
        }
    }
}
