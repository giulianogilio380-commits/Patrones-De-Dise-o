public class ProcesadorCompra {
    private final Pasarela pasarela;   // depende de la abstraccion, no del Singleton

    public ProcesadorCompra(Pasarela pasarela) {
        if (pasarela == null) throw new IllegalArgumentException("Pasarela requerida");
        this.pasarela = pasarela;
    }

    public boolean comprar(double importe) {
        return pasarela.pagar(importe);
    }
}
