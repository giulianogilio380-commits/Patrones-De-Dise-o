public class Aplicacion {
    private final ProcesadorCompra procesador;

    public Aplicacion(ProcesadorCompra procesador) { this.procesador = procesador; }

    public void ejecutarCompra(double importe) { procesador.comprar(importe); }
}
