# Ejercicio 9: Fábrica avanzada de conectores IoT para telemetría

**Patrón:** Factory Method  |  **Serie:** 2.E.1

## De qué trata
Una plataforma industrial recibe datos por MQTT, HTTP o CoAP y necesita crear, validar y registrar conectores, con posibilidad de agregar protocolos nuevos en ejecución.

## Cómo se resolvió
- `Configuracion` valida dirección y credencial. `Conectores` (abstracta) maneja el estado (CREADO, CONECTADO, ERROR, DESCONECTADO) con métodos sincronizados.
- `conectorMqtt`, `conectorHttp` y `conectorCoap` validan que la dirección use un esquema seguro (mqtts, https, coaps).
- `conectorMuestra` es el creador: `crearConector()` abstracto e `iniciarConector()`, que crea, conecta y envuelve los fallos en una excepción clara.
- `registroConectores` (con `ConcurrentHashMap`) permite registrar creadores nuevos en ejecución y cuenta cuántos conectores se crearon por protocolo.

## Archivos (`src/`)
`Conectores.java`, `Configuracion.java`, `Main.java`, `conectorCoap.java`, `conectorHttp.java`, `conectorMqtt.java`, `conectorMuestra.java`, `crearCoap.java`, `crearHttp.java`, `crearMqtt.java`, `registroConectores.java`


