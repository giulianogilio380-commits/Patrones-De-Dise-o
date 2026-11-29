public class ServicioRetiro implements ServicioEnvio {
    @Override
    public ResultadoEnvio calcular(PedidoEnvio pedido) {
        return new ResultadoEnvio(0, "Disponible para retirar en sucursal");
    }
}
