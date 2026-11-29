public class AlertaConsola implements Alerta {
    @Override
    public void enviar(String mensaje) {
        System.out.println("ALERTA DEL SISTEMA: " + mensaje);
    }
}
