public class CreadorRetiro extends CreadorEnvio {
    @Override
    public ServicioEnvio crearServicio() {
        return new ServicioRetiro();
    }

    @Override
    protected void validarDestino(PedidoEnvio pedido) {
        if (pedido.getCodigoSucursal() == null || pedido.getCodigoSucursal().isBlank()) {
            throw new IllegalArgumentException("Debe indicar la sucursal donde se retirara el pedido.");
        }
    }
}
