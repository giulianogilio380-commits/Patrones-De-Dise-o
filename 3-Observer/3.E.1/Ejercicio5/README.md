# Ejercicio 5: Monitor de sensores de humos en edificio inteligente

**Patrón:** Observer  |  **Serie:** 3.E.1

## De qué trata
Los sensores de humo deben avisar a la central de alarmas, a los rociadores y a conserjería, indicando dónde está el peligro.

## Cómo se resolvió
- `SensorHumo` (con su ubicación) es el sujeto; `detectarHumo(nivel)` notifica solo si hay humo.
- `ObservadorEmergencia.atenderAlerta(ubicacion, nivel)` lo implementan `CentralAlarmas`, `SistemaRociadores` y `Conserjeria`.
- Agregar un nuevo dispositivo no requiere tocar el sensor, y un mismo observador puede escuchar varios sensores.

## Archivos (`src/`)
`CentralAlarmas.java`, `Conserjeria.java`, `Main.java`, `ObservadorEmergencia.java`, `SensorHumo.java`, `SistemaRociadores.java`

