public class crearGz extends compresorMuestra {
    @Override
    public Compresores crearCompresor() {
        return new compresorGz();
    }
}
