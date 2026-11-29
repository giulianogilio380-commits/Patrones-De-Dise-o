public class Main {
    public static void main(String[] args) {
        registroConectores registro = new registroConectores();

        // Los protocolos se registran y pueden ampliarse en tiempo de ejecucion.
        registro.registrar("mqtt", new crearMqtt());
        registro.registrar("http", new crearHttp());
        registro.registrar("coap", new crearCoap());

        Configuracion datos = new Configuracion(
                "mqtts://sensor-planta-1", "credencial-segura", true);

        try {
            Conectores conector = registro.crear("mqtt", datos);
            System.out.println("Estado inicial: " + conector.getEstado());
            System.out.println("Conectores MQTT creados: " + registro.getCantidadCreados("mqtt"));

            conector.desconectar();
            System.out.println("Estado final: " + conector.getEstado());
        } catch (IllegalStateException error) {
            System.out.println("Error: " + error.getMessage());
        }
    }
}
