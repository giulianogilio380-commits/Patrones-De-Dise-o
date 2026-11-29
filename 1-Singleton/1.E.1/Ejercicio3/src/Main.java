public class Main {
    public static void main(String[] args) {
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        System.out.println("Mismo logger: " + (logger1 == logger2));
        logger1.info("La aplicación se inició.");
        logger2.warning("El sistema está en observación.");
        logger1.error("Se produjo un error de ejemplo.");
    }
}
