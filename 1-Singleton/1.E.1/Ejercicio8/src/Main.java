public class Main {
    public static void main(String[] args) {
        // Raiz de composicion: unico lugar que conoce el Singleton.
        Pasarela real = PasarelaPago.getInstancia();
        Aplicacion app = new Aplicacion(new ProcesadorCompra(real));
        app.ejecutarCompra(15000);
        System.out.println("La instancia es unica: " + (real == PasarelaPago.getInstancia()));

        // Prueba aislada: un doble de prueba reemplaza a la pasarela real.
        final int[] llamadas = {0};
        Pasarela doble = importe -> { llamadas[0]++; return true; };
        new Aplicacion(new ProcesadorCompra(doble)).ejecutarCompra(500);
        System.out.println("Llamadas al doble de prueba: " + llamadas[0]);
    }
}
