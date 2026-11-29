import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        ColectorMetricas colector = ColectorMetricas.getInstancia();
        ExecutorService pool = Executors.newFixedThreadPool(5);

        for (int i = 0; i < 100; i++) {
            final int numero = i;
            pool.submit(() -> {
                colector.incrementar("solicitudesHTTP");
                colector.registrarLatencia("endpoint", 10 + numero % 5);
            });
        }

        pool.shutdown();
        pool.awaitTermination(5, TimeUnit.SECONDS);
        System.out.println(colector.exportar());
    }
}
