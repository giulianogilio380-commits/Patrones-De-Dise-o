public class Main {
    public static void main(String[] args) {
        Configuracion config = Configuracion.getInstance();

        System.out.println("Idioma inicial: " + config.getValor("Language"));
        config.setValor("Language", "Spanish");
        System.out.println("Nuevo idioma: " + config.getValor("Language"));

        Configuracion otraReferencia = Configuracion.getInstance();
        System.out.println("Misma instancia: " + (config == otraReferencia));
    }
}
