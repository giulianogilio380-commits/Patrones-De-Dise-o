import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    public static void main(String[] args) throws Exception {
        AdministradorTurnos g = AdministradorTurnos.getInstancia();
        g.agregarHorario("Dra. López", "2026-12-01", "10:00");
        g.agregarHorario("Dra. López", "2026-12-01", "10:30");

        Recepcion recepcion = new Recepcion();
        PuestoAutoservicio auto = new PuestoAutoservicio();

        System.out.println("Antes de reservar:");
        recepcion.consultarAgenda();

        AtomicInteger exitos = new AtomicInteger();
        ExecutorService pool = Executors.newFixedThreadPool(20);
        CountDownLatch salida = new CountDownLatch(1);
        for (int i = 1; i <= 20; i++) {
            final int n = i;
            pool.submit(() -> {
                salida.await();   // los 20 hilos disparan casi a la vez sobre el MISMO turno
                boolean ok = (n % 2 == 0)
                        ? recepcion.reservar("Paciente" + n, "Dra. López", "2026-12-01", "10:00")
                        : auto.reservar("Paciente" + n, "Dra. López", "2026-12-01", "10:00");
                if (ok) exitos.incrementAndGet();
                return null;
            });
        }
        salida.countDown();
        pool.shutdown();
        pool.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("Reservas exitosas sobre el mismo turno: " + exitos.get());
        System.out.println("Después de reservar (consulta desde ambos componentes):");
        recepcion.consultarAgenda();
        auto.consultarAgenda();

        System.out.println("Cancelar turno inexistente: " + auto.cancelar("Dra. López", "2026-12-02", "09:00"));
        auto.consultarAgenda();   // la agenda no cambió
        System.out.println("Cancelar turno existente: " + recepcion.cancelar("Dra. López", "2026-12-01", "10:00"));
        recepcion.consultarAgenda();
    }
}
