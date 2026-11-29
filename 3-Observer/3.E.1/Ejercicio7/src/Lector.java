public class Lector implements ObservadorNoticia {
    private final String nombre;
    public Lector(String nombre) { this.nombre = nombre; }
    public void recibir(Noticia noticia) {
        System.out.println(nombre + " recibió [" + noticia.categoria() + "]: " + noticia.titulo());
    }
}
