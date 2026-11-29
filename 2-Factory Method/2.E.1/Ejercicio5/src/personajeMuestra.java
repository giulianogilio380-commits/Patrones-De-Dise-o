public abstract class personajeMuestra {
    public abstract Personajes crearPersonaje();

    public void mostrarPersonaje() {
        Personajes personaje = crearPersonaje();
        personaje.mostrar();
    }
}
