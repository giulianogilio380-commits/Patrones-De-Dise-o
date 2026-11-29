public class crearGuerrero extends personajeMuestra {
    @Override
    public Personajes crearPersonaje() {
        return new guerrero();
    }
}
