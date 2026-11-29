import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        AuditorSeguridad auditor = AuditorSeguridad.getInstancia();
        ExecutorService pool = Executors.newFixedThreadPool(4);

        for (int i = 1; i <= 12; i++) {
            final int numero = i;
            pool.submit(() -> auditor.registrar(
                    "SESION-" + (numero % 3 + 1), "Operación crítica " + numero));
        }

        pool.shutdown();
        pool.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("Total de eventos: " + auditor.cantidad());
        List<EventoAuditoria> eventos = auditor.trazaCompleta();
        for (EventoAuditoria evento : eventos) {
            System.out.println(evento);
        }
    }
}
