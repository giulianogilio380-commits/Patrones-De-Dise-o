import java.util.List;

public class Main {
    public static void main(String[] args) {
        Terminal terminal1 = new Terminal("Terminal 1");
        Terminal terminal2 = new Terminal("Terminal 2");
        Terminal terminal3 = new Terminal("Terminal 3");

        for (int i = 1; i <= 20; i++) {
            if (i % 3 == 0) {
                terminal1.solicitar();
            } else if (i % 3 == 1) {
                terminal2.solicitar();
            } else {
                terminal3.solicitar();
            }
        }

        GeneradorTurnos generador = GeneradorTurnos.getInstancia();
        System.out.println("Último: " + generador.getUltimo());
        List<String> historial = generador.getHistorial();
        for (String numero : historial) {
            System.out.println(numero);
        }
    }
}
