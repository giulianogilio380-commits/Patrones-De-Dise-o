public class BaseDeDatos {
    private static final BaseDeDatos INSTANCIA = new BaseDeDatos();

    private final String data = "jdbc:mysql://localhost:3306/mi_base";
    private boolean conectada;

    private BaseDeDatos() {
        conectada = false;
    }

    public static BaseDeDatos getInstance() {
        return INSTANCIA;
    }

    public synchronized void activa() {
        if (!conectada) {
            conectada = true;
            System.out.println("Conexión a la base de datos establecida.");
        }
    }

    public synchronized void desactivar() {
        if (conectada) {
            conectada = false;
            System.out.println("Conexión cerrada.");
        }
    }

    public synchronized String getData() {
        if (conectada) {
            return data;
        }
        return "ERROR: conexión cerrada.";
    }

    public synchronized String testing() {
        return conectada ? "CONECTADA" : "DESCONECTADA";
    }

    public synchronized String consulta(String consulta) {
        if (!conectada) {
            return "ERROR: no hay una conexión activa.";
        }
        if (consulta == null || consulta.isBlank()) {
            return "ERROR: la consulta está vacía.";
        }
        return "Consulta ejecutada usando la conexión única: " + consulta;
    }

    public synchronized String actualizacion(String actualizacion) {
        if (!conectada) {
            return "ERROR: no hay una conexión activa.";
        }
        if (actualizacion == null || actualizacion.isBlank()) {
            return "ERROR: la actualización está vacía.";
        }
        return "Actualización ejecutada usando la conexión única: " + actualizacion;
    }
}
