public class crearZip extends compresorMuestra {
    @Override
    public Compresores crearCompresor() {
        return new compresorZip();
    }
}
