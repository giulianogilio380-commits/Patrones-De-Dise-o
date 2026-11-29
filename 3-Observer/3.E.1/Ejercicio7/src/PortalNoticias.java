import java.util.*;

public class PortalNoticias {
    private final Map<String, List<ObservadorNoticia>> suscriptores = new HashMap<>();
    public void suscribir(String categoria, ObservadorNoticia usuario) {
        suscriptores.computeIfAbsent(categoria, k -> new ArrayList<>());
        if (!suscriptores.get(categoria).contains(usuario)) suscriptores.get(categoria).add(usuario);
    }
    public void desuscribir(String categoria, ObservadorNoticia usuario) {
        List<ObservadorNoticia> lista = suscriptores.get(categoria);
        if (lista != null) lista.remove(usuario);
    }
    public void publicar(Noticia noticia) {
        System.out.println("Nueva noticia: " + noticia.titulo());
        List<ObservadorNoticia> lista = suscriptores.getOrDefault(noticia.categoria(), List.of());
        for (ObservadorNoticia usuario : new ArrayList<>(lista)) usuario.recibir(noticia);
    }
}
