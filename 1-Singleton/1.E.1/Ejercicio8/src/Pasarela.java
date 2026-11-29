/**
 * Abstraccion que conocen los consumidores. Permite inyectar la pasarela real
 * (Singleton) o un doble de prueba, sin que el consumidor dependa de la clase concreta.
 */
public interface Pasarela {
    boolean pagar(double importe);
}
