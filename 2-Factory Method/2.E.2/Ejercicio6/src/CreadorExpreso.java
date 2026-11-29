public class CreadorExpreso extends CreadorEnvio {
    @Override
    public ServicioEnvio crearServicio() {
        return new ServicioExpreso();
    }

    @Override
    protected void validarDestino(PedidoEnvio pedido) {
        if (pedido.getProvincia() == null || pedido.getProvincia().isBlank()
                || !codigoPostalValido(pedido.getCodigoPostal())) {
            throw new IllegalArgumentException("El envio expreso requiere un destino completo.");
        }
        if (pedido.getPesoKg() > 20 || pedido.getDistanciaKm() > 1000) {
            throw new IllegalArgumentException("El envio expreso admite hasta 20 kg y 1000 km.");
        }
    }
}
