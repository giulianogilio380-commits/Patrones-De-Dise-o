import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        GestorImpresion gestor = GestorImpresion.getInstancia();
        ExecutorService pool = Executors.newFixedThreadPool(10);

        for (int i = 1; i <= 30; i++) {
            final int numero = i;
            pool.submit(() -> {
                Documento documento = new Documento(
                        "D" + numero,
                        "Documento" + numero,
                        "Sector" + (numero % 3 + 1),
                        2);
                gestor.encolar(documento);
            });
        }

        pool.shutdown();
        pool.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("En cola: " + gestor.pendientes());
        while (gestor.procesarUno() != null) {
            // Se procesa un documento por vuelta.
        }
        System.out.println("Procesados: " + gestor.informe().size());
    }
}
