public class arquero extends Personajes {
    public arquero() {
        super(110, 30, 12, "Arco");
    }

    @Override
    public void mostrar() {
        System.out.println("ARQUERO | Vida: " + getVida() + " | Ataque: " + getAtaque()
                + " | Defensa: " + getDefensa() + " | Arma: " + getArma());
    }
}
