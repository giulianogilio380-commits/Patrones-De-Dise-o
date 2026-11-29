public class ConfiguracionHospital {
    private static volatile ConfiguracionHospital instancia;
    private String nombre = "Hospital Central", apertura = "08:00", cierre = "20:00";
    private int duracion = 30;
    private ConfiguracionHospital() {
    }
    public static ConfiguracionHospital getInstancia() {
        if (instancia == null) {
            synchronized (ConfiguracionHospital.class) {
                if (instancia == null) instancia = new ConfiguracionHospital();
            }
        }
        return instancia;
    }
    public synchronized String getNombre() {
        return nombre;
    }
    public synchronized void setNombre(String n) {
        if (n == null || n.isBlank()) throw new IllegalArgumentException("Nombre vacío");
        nombre = n;
    }
    public synchronized String getHorario() {
        return apertura + " a " + cierre;
    }
    public synchronized void setHorario(String a, String c) {
        if (java.time.LocalTime.parse(c).isBefore(java.time.LocalTime.parse(a)) || a.equals(c)) throw new IllegalArgumentException("Horario inválido");
        apertura = a;
        cierre = c;
    }
    public synchronized int getDuracion() {
        return duracion;
    }
    public synchronized void setDuracion(int d) {
        if (d <= 0) throw new IllegalArgumentException("Duración inválida");
        duracion = d;
    }
}
