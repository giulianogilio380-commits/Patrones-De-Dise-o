# Ejercicio 9: Fábrica avanzada de sensores ambientales para IoT

**Patrón:** Factory Method  |  **Serie:** 2.E.2

## De qué trata
Una plataforma de telemetría lee sensores ModBus, I2C y SPI. Hay que validarlos al inicializar, manejar fallos y registrar protocolos nuevos sin tocar el código base.

## Cómo se resolvió
- `ConfiguracionSensor` valida bus y frecuencia. `Sensor` (interfaz) y `SensorBase` manejan estados (CREADO, INICIALIZADO, CERRADO) y cuentan lecturas, con sincronización.
- `SensorModBus` (dirección 1–247), `SensorI2C` (3–119) y `SensorSPI` (0–15) validan su dirección.
- `CreadorSensor` es el creador: `crearProducto()` abstracto y `crearSensor()` (final), que crea, inicializa y envuelve cualquier fallo en una excepción clara.
- `CreadorModBus`, `CreadorI2C` y `CreadorSPI` devuelven cada sensor. `RegistroSensores` (concurrente) permite registrar protocolos en ejecución.

## Archivos (`src/`)
`ConfiguracionSensor.java`, `CreadorI2C.java`, `CreadorModBus.java`, `CreadorSPI.java`, `CreadorSensor.java`, `Main.java`, `RegistroSensores.java`, `Sensor.java`, `SensorBase.java`, `SensorI2C.java`, `SensorModBus.java`, `SensorSPI.java`


