public abstract class Enemigo {
    private final int salud;
    private final int danoAtaque;
    private final int velocidad;
    private final String tactica;

    protected Enemigo(int salud, int danoAtaque, int velocidad, String tactica) {
        this.salud = salud;
        this.danoAtaque = danoAtaque;
        this.velocidad = velocidad;
        this.tactica = tactica;
    }

    public void mostrarInformacion() {
        System.out.println("Tipo: " + getClass().getSimpleName());
        System.out.println("Salud: " + salud + " | Danio: " + danoAtaque
                + " | Velocidad: " + velocidad);
        System.out.println("Tactica inicial: " + tactica);
        System.out.println();
    }
}
