public class Main {
    public static void main(String[] args) {
        MercadoDivisas dolar = new MercadoDivisas("Dólar", 1000);
        MercadoDivisas euro = new MercadoDivisas("Euro", 1100);
        PanelDivisas grafico = new PanelDivisas("Gráfico");
        PanelDivisas tabla = new PanelDivisas("Tabla de conversión");
        dolar.suscribir(grafico); dolar.suscribir(tabla);
        euro.suscribir(grafico); euro.suscribir(tabla);
        dolar.actualizar(1020);
        euro.actualizar(1080);
    }
}
