import java.util.Locale;

public class GeneradorTicket implements GeneradorComprobante {
    @Override
    public void generar(Venta venta) {
        System.out.println("========== TICKET DE CAJA ==========");
        System.out.println("Producto: " + venta.getDescripcion());
        System.out.println("Cantidad: " + venta.getCantidad());
        System.out.printf(Locale.US, "Precio unitario: $%.2f%n", venta.getPrecioUnitario());
        System.out.printf(Locale.US, "Subtotal: $%.2f%n", venta.getSubtotal());
        System.out.printf(Locale.US, "Impuesto (%.2f%%): $%.2f%n",
                venta.getPorcentajeImpuesto(), venta.getImpuesto());
        System.out.printf(Locale.US, "TOTAL: $%.2f%n", venta.getTotal());
        System.out.println("====================================");
    }
}
