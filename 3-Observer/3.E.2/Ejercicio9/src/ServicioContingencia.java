public class ServicioContingencia implements ObservadorAlerta {
    private final String nombre;
    public ServicioContingencia(String nombre) { this.nombre = nombre; }
    public void recibir(AlertaServidor alerta) {
        System.out.println(nombre + " atendió " + alerta.tipo() + " (severidad " + alerta.severidad() + "): " + alerta.descripcion());
    }
}
