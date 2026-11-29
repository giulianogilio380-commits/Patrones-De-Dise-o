# Ejercicio 7: Sistema de suscripción a canales de noticias digitales

**Patrón:** Observer  |  **Serie:** 3.E.1

## De qué trata
Un portal envía cada artículo solo a los lectores suscritos a su categoría (Tecnología, Deportes, Economía).

## Cómo se resolvió
- `PortalNoticias` guarda un mapa categoría → lista de observadores y hace de intermediario.
- `publicar(noticia)` notifica solo a los suscritos a la categoría de esa noticia.
- `ObservadorNoticia.recibir(Noticia)` lo implementa `Lector`.

## Archivos (`src/`)
`Lector.java`, `Main.java`, `Noticia.java`, `ObservadorNoticia.java`, `PortalNoticias.java`


