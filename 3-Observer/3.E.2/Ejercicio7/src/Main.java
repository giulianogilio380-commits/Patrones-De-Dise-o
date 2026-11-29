public class Main {
    public static void main(String[] args) {
        PlataformaCanales plataforma = new PlataformaCanales();
        Usuario ana = new Usuario("Ana");
        Usuario tomas = new Usuario("Tomás");

        plataforma.suscribir("CanalJuegos", ana);
        plataforma.suscribir("CanalCocina", tomas);
        plataforma.suscribir("CanalCocina", ana);

        plataforma.publicarVideo("CanalJuegos", "Nuevo análisis", "Análisis del juego de la semana.");
        plataforma.publicarVideo("CanalCocina", "Receta fácil", "Preparación paso a paso.");

        System.out.println("\nAna cancela su suscripción a CanalCocina:");
        plataforma.desuscribir("CanalCocina", ana);
        plataforma.publicarVideo("CanalCocina", "Postre rápido", "Listo en 10 minutos.");

        System.out.println("\nCanal sin seguidores:");
        plataforma.publicarVideo("CanalMusica", "Estreno", "Nuevo álbum.");
    }
}
