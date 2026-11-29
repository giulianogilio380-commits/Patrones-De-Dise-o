public abstract class CreadorEnvio {
    public abstract ServicioEnvio crearServicio();
    protected abstract void validarDestino(PedidoEnvio pedido);

    public final ResultadoEnvio procesar(PedidoEnvio pedido) {
        if (pedido == null || pedido.getTipoEnvio() == null) {
            throw new IllegalArgumentException("El pedido y el tipo de envio son obligatorios.");
        }
        if (!Double.isFinite(pedido.getPesoKg()) || pedido.getPesoKg() <= 0) {
            throw new IllegalArgumentException("El peso debe ser positivo.");
        }
        if (!Double.isFinite(pedido.getDistanciaKm()) || pedido.getDistanciaKm() < 0) {
            throw new IllegalArgumentException("La distancia no puede ser negativa.");
        }
        validarDestino(pedido);
        return crearServicio().calcular(pedido);
    }

    protected boolean codigoPostalValido(String codigoPostal) {
        return codigoPostal != null && codigoPostal.matches("\\d{4,8}");
    }
}
