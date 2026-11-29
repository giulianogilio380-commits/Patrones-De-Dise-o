import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService pool = Executors.newFixedThreadPool(10);

        for (int i = 1; i <= 30; i++) {
            final int numero = i;
            pool.submit(() -> {
                boolean reservada = GestorReservas.getInstancia().reservar("Socio" + numero);
                String resultado = reservada ? "reservado" : "sin cupo";
                System.out.println("Socio" + numero + ": " + resultado);
            });
        }

        pool.shutdown();
        pool.awaitTermination(5, TimeUnit.SECONDS);

        GestorReservas gestor = GestorReservas.getInstancia();
        System.out.println("Reservas activas: " + gestor.getReservas().size()
                + " | disponibles: " + gestor.disponibles());
        gestor.cancelar("Socio1");
        System.out.println("Luego de cancelar: " + gestor.disponibles());
    }
}
