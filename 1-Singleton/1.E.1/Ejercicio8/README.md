# Ejercicio 8: Refactorización hacia inyección de dependencias

**Patrón:** Singleton  |  **Serie:** 1.E.1

## De qué trata
Una aplicación vieja llamaba al Singleton de pasarela de pago desde todos lados, lo que impedía probarla con dobles de prueba.

## Cómo se resolvió
- `PasarelaPago` sigue siendo Singleton (constructor privado y `getInstancia()`), pero ahora implementa la interfaz `Pasarela`.
- `ProcesadorCompra` y `Aplicacion` reciben la pasarela por constructor y dependen de la interfaz, no del Singleton.
- Solo el `Main` (raíz de composición) conoce `getInstancia()`. Además muestra un doble de prueba que reemplaza a la pasarela real.

## Archivos (`src/`)
`Aplicacion.java`, `Main.java`, `Pasarela.java`, `PasarelaPago.java`, `ProcesadorCompra.java`


