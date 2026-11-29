public class CreadorDocente extends CreadorPerfil {
    @Override
    public Perfil crearPerfil() {
        return new Docente();
    }
}
