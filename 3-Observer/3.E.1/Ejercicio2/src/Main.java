public class Main {
    public static void main(String[] args) {
        MotorReproductor motor = new MotorReproductor();
        motor.suscribir(new VistaReproductor("Barra inferior"));
        motor.suscribir(new VistaReproductor("Miniatura flotante"));
        motor.suscribir(new VistaReproductor("Widget principal"));
        motor.cambiarReproduccion("Persiana americana", "Reproduciendo");
        motor.cambiarEstado("Pausado");
        motor.cambiarEstado("Detenido");
    }
}
