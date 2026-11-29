public class Estadisticas implements ObservadorTarea {
    public void cambioEstado(String nombre, String estado) {
        System.out.println("Estadísticas: cambio registrado para " + nombre + " -> " + estado);
    }
}
