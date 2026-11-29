# Ejercicio 5: Automatización de persianas según sensor de luz solar

**Patrón:** Observer  |  **Serie:** 3.E.2

## De qué trata
Un sensor de luz debe ordenar cerrar las persianas y atenuar las luces.

## Cómo se resolvió
- `SensorLuz` mide un valor de 0 a 100 y notifica a sus observadores.
- `ObservadorLuz.cambiarIluminacion(intensidad)` lo implementan `Persianas` y `LucesInterior`, que actúan si la luz supera 70.
- Agregar un dispositivo nuevo no requiere modificar el sensor.

## Archivos (`src/`)
`LucesInterior.java`, `Main.java`, `ObservadorLuz.java`, `Persianas.java`, `SensorLuz.java`

