public class ServicioCorreoPostal implements ServicioEnvio {
    @Override
    public ResultadoEnvio calcular(PedidoEnvio pedido) {
        double costo = 1200 + (pedido.getPesoKg() * 350) + (pedido.getDistanciaKm() * 8);
        return new ResultadoEnvio(costo, "3 a 6 dias habiles");
    }
}
