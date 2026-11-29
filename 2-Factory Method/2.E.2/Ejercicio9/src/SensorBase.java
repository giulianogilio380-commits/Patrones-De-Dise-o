import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public abstract class SensorBase implements Sensor {
    protected final ConfiguracionSensor configuracion;
    private final AtomicReference<String> estado = new AtomicReference<>("CREADO");
    private final AtomicLong cantidadLecturas = new AtomicLong();

    protected SensorBase(ConfiguracionSensor configuracion) {
        if (configuracion == null) {
            throw new IllegalArgumentException("La configuracion del sensor es obligatoria.");
        }
        this.configuracion = configuracion;
    }

    protected abstract void validarDireccion();
    protected abstract String obtenerNombreProtocolo();

    @Override
    public synchronized void inicializar() {
        if (!estado.get().equals("CREADO")) {
            throw new IllegalStateException("El sensor no se encuentra en estado CREADO.");
        }
        validarDireccion();
        estado.set("INICIALIZADO");
    }

    @Override
    public synchronized String leer() {
        if (!estado.get().equals("INICIALIZADO")) {
            throw new IllegalStateException("El sensor no esta inicializado.");
        }
        long numero = cantidadLecturas.incrementAndGet();
        return obtenerNombreProtocolo() + " | Lectura " + numero
                + " | Valor simulado: 23.5 grados";
    }

    @Override
    public String getEstado() {
        return estado.get();
    }

    @Override
    public synchronized void cerrar() {
        estado.set("CERRADO");
    }
}
