public class Main {
    public static void main(String[] args) {
        RegistroEnvios registro = new RegistroEnvios();
        registro.registrar(TipoEnvio.CORREO_POSTAL, new CreadorCorreoPostal());
        registro.registrar(TipoEnvio.EXPRESO, new CreadorExpreso());
        registro.registrar(TipoEnvio.RETIRO_SUCURSAL, new CreadorRetiro());

        PedidoEnvio pedido = new PedidoEnvio(TipoEnvio.CORREO_POSTAL,
                3.5, 120, "Mendoza", "5570", null);
        registro.calcular(pedido).mostrar();

        PedidoEnvio retiro = new PedidoEnvio(TipoEnvio.RETIRO_SUCURSAL,
                2, 0, "Mendoza", null, "SUC-01");
        registro.calcular(retiro).mostrar();
    }
}
