public class Main {
    public static void main(String[] args) {
        PortalNoticias portal = new PortalNoticias();
        Lector ana = new Lector("Ana");
        Lector Luis = new Lector("Luis");
        portal.suscribir("Tecnología", ana);
        portal.suscribir("Deportes", Luis);
        portal.publicar(new Noticia("Tecnología", "Nuevo procesador", "Lanzamiento anunciado."));
        portal.publicar(new Noticia("Deportes", "Final del torneo", "Resultado del partido."));
    }
}
