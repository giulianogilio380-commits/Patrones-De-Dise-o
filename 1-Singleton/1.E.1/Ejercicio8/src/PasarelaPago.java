/**
 * Singleton: conserva su control interno de instancia unica (constructor privado +
 * getInstancia()), pero implementa Pasarela para poder ser provisto por inyeccion.
 */
public final class PasarelaPago implements Pasarela {
    private static final PasarelaPago INSTANCIA = new PasarelaPago();

    private PasarelaPago() { }

    public static PasarelaPago getInstancia() { return INSTANCIA; }

    @Override
    public boolean pagar(double importe) {
        if (importe <= 0) throw new IllegalArgumentException("Importe invalido");
        System.out.println("Pago procesado: $" + importe);
        return true;
    }
}
