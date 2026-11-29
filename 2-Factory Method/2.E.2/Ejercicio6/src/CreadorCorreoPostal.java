public class CreadorCorreoPostal extends CreadorEnvio {
    @Override
    public ServicioEnvio crearServicio() {
        return new ServicioCorreoPostal();
    }

    @Override
    protected void validarDestino(PedidoEnvio pedido) {
        if (pedido.getProvincia() == null || pedido.getProvincia().isBlank()
                || !codigoPostalValido(pedido.getCodigoPostal())) {
            throw new IllegalArgumentException("Correo postal requiere provincia y codigo postal valido.");
        }
        if (pedido.getPesoKg() > 30) {
            throw new IllegalArgumentException("Correo postal admite hasta 30 kg.");
        }
    }
}
