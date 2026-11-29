# Ejercicio 7: Sistema de suscripción a canales de video streaming

**Patrón:** Observer  |  **Serie:** 3.E.2

## De qué trata
Cuando un creador sube un video, solo lo reciben los seguidores de ese canal.

## Cómo se resolvió
- `PlataformaCanales` es el gestor de eventos: un mapa identificador de canal → lista de seguidores.
- `publicarVideo(idCanal, titulo, descripcion)` crea un `Video` (metadatos) y lo envía solo a los seguidores de ese canal.
- `ObservadorCanal.recibirVideo(Video)` lo implementa `Usuario`. Se puede suscribir y cancelar, y un canal sin seguidores no genera errores.

## Archivos (`src/`)
`Main.java`, `ObservadorCanal.java`, `PlataformaCanales.java`, `Usuario.java`, `Video.java`

