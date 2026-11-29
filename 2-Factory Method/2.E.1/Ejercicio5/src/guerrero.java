public class guerrero extends Personajes {
    public guerrero() {
        super(150, 25, 20, "Espada");
    }

    @Override
    public void mostrar() {
        System.out.println("GUERRERO | Vida: " + getVida() + " | Ataque: " + getAtaque()
                + " | Defensa: " + getDefensa() + " | Arma: " + getArma());
    }
}
