public class Usuario implements ObservadorCanal {
    private final String nombre;

    public Usuario(String nombre) { this.nombre = nombre; }

    @Override
    public void recibirVideo(Video video) {
        System.out.println("  " + nombre + " recibió alerta de " + video.canal() + ": " + video.titulo());
    }
}
