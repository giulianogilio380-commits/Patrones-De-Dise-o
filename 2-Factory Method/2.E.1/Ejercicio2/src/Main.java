public class Main {
    public static void main(String[] args) {

        mostrarConexiones Activar;

        //Muestra la coneccion de SQLite
        Activar = new conexionSQLite();
        Activar.mostrarConexion();

        //Muestra la coneccion PostegreSQL
        Activar = new conexionPostegreSQL();
        Activar.mostrarConexion();

    }
}