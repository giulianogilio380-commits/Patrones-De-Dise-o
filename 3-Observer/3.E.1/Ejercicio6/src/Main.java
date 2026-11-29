public class Main {
    public static void main(String[] args) {
        Mercado mercado = new Mercado("ACME", 100.0);
        mercado.suscribir(new PanelInversor("Gráfico"));
        mercado.suscribir(new PanelInversor("Resumen"));
        mercado.suscribir(new PanelInversor("Alerta de volatilidad"));
        mercado.actualizarPrecio(108.5);
        mercado.actualizarPrecio(105.0);
    }
}
