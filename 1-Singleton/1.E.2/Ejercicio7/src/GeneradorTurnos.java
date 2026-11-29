import java.util.*;
public class GeneradorTurnos {
    private static final GeneradorTurnos INSTANCIA = new GeneradorTurnos();
    private int ultimo = 0;
    private final List<String> historial = new ArrayList<>();
    private GeneradorTurnos() {
    }
    public static GeneradorTurnos getInstancia() {
        return INSTANCIA;
    }
    public synchronized int generar(String terminal) {
        int numero = ++ultimo;
        historial.add("N° " + numero + " solicitado desde " + terminal);
        return numero;
    }
    public synchronized int getUltimo() {
        return ultimo;
    }
    public synchronized List<String> getHistorial() {
        return new ArrayList<>(historial);
    }
}
