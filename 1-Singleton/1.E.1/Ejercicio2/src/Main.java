public class Main {
    public static void main(String[] args) {
        BaseDeDatos D1 = BaseDeDatos.getInstance();
        BaseDeDatos D2 = BaseDeDatos.getInstance();

        System.out.println("Bienvenido al programa");
        System.out.println("Misma conexión: " + (D1 == D2));
        System.out.println(D1.testing());

        D1.activa();
        System.out.println("Estado desde D2: " + D2.testing());
        System.out.println("Dirección: " + D2.getData());
        System.out.println(D1.consulta("SELECT * FROM usuarios"));
        System.out.println(D2.actualizacion("UPDATE usuarios SET nombre = 'Pepe' WHERE id = 1"));

        D2.desactivar();
        System.out.println("Estado desde D1: " + D1.testing());
        System.out.println(D1.consulta("SELECT * FROM usuarios"));
    }
}
