# **Ejercicio 1: Generador Básico de Documentos de Texto**

**Patrón:** Factory Method | **Serie:** 2.E.1

## **De qué trata**

Una aplicación de ofimática necesita crear diferentes tipos de documentos editables, como documentos de texto plano y documentos enriquecidos, sin que el código principal dependa directamente de las clases concretas de cada formato.

## **Cómo se resolvió**

- `Documento` (interfaz) define el método `abrir()`, que implementan `DocumentoTextoPlano` y `DocumentoEnriquecido`.
- `CreadorDocumento` (clase abstracta) declara `crearDocumento()` (método de fábrica) y `abrirDocumento()`, que crea el documento y lo abre.
- `CreadorTextoPlano` y `CreadorDocumentoEnriquecido` sobrescriben el método de fábrica y devuelven el tipo de documento correspondiente.
- El `Main` utiliza los creadores concretos para abrir los documentos, sin instanciar directamente las clases de documentos.

## **Archivos (**`src/`**)**

`Documento.java`, `Main.java`, `CreadorDocumento.java`, `CreadorTextoPlano.java`, `CreadorDocumentoEnriquecido.java`, `DocumentoTextoPlano.java`, `DocumentoEnriquecido.java`

