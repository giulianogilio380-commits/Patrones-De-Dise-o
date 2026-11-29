public class ServicioExpreso implements ServicioEnvio {
    @Override
    public ResultadoEnvio calcular(PedidoEnvio pedido) {
        double costo = 2500 + (pedido.getPesoKg() * 500) + (pedido.getDistanciaKm() * 14);
        return new ResultadoEnvio(costo, "1 a 2 dias habiles");
    }
}
