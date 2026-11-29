public class mago extends Personajes {
    public mago() {
        super(80, 40, 8, "Baston magico");
    }

    @Override
    public void mostrar() {
        System.out.println("MAGO | Vida: " + getVida() + " | Ataque: " + getAtaque()
                + " | Defensa: " + getDefensa() + " | Arma: " + getArma());
    }
}
