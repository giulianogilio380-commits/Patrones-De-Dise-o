# Ejercicio 4: Servicio de caché en memoria

**Patrón:** Singleton  |  **Serie:** 1.E.1

## De qué trata
Una plataforma web guarda perfiles consultados con frecuencia en una caché compartida y limitada.

## Cómo se resolvió
- `AlmacenamientoTemp` es un Singleton de inicialización diferida: se crea la primera vez que se pide con `getInstance()`.
- Guarda los datos en un `HashMap` privado; ofrece `almacenar`, `recuperar`, `eliminar`, `existencia` y `actualizar`, todos validados y sincronizados.
- No permite claves repetidas al almacenar (hay que usar `actualizar`).

## Archivos (`src/`)
`AlmacenamientoTemp.java`, `Main.java`


