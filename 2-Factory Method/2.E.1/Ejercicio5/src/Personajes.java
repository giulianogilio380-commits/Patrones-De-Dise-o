public abstract class Personajes {
    private final int vida;
    private final int ataque;
    private final int defensa;
    private final String arma;

    public Personajes(int vida, int ataque, int defensa, String arma) {
        this.vida = vida;
        this.ataque = ataque;
        this.defensa = defensa;
        this.arma = arma;
    }

    public abstract void mostrar();

    public int getVida() { return vida; }
    public int getAtaque() { return ataque; }
    public int getDefensa() { return defensa; }
    public String getArma() { return arma; }
}
