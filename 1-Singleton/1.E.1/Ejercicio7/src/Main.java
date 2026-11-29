import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        ImpresoraCentral impresora = ImpresoraCentral.getInstancia();
        ExecutorService pool = Executors.newFixedThreadPool(4);

        for (int i = 1; i <= 8; i++) {
            final int numero = i;
            pool.submit(() -> {
                Documento documento = new Documento("Archivo" + numero, "Usuario" + numero);
                impresora.encolar(documento);
            });
        }

        pool.shutdown();
        pool.awaitTermination(3, TimeUnit.SECONDS);

        System.out.println("Pendientes: " + impresora.pendientes());
        impresora.procesar();
    }
}
