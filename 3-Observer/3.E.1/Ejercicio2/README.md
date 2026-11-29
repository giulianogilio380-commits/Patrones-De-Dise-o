# Ejercicio 2: Sincronizador de interfaz para reproductor multimedia

**Patrón:** Observer  |  **Serie:** 3.E.1

## De qué trata
Tres vistas (barra, miniatura y widget) deben mostrar siempre el estado y la canción actuales.

## Cómo se resolvió
- `MotorReproductor` es el sujeto: guarda canción y estado y mantiene la lista (`CopyOnWriteArrayList`).
- `ObservadorReproductor.actualizar(cancion, estado)` lo implementa `VistaReproductor`.
- Las vistas no consultan periódicamente: reaccionan solo cuando el motor las notifica.

## Archivos (`src/`)
`Main.java`, `MotorReproductor.java`, `ObservadorReproductor.java`, `VistaReproductor.java`
