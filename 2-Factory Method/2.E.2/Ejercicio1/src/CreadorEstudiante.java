public class CreadorEstudiante extends CreadorPerfil {
    @Override
    public Perfil crearPerfil() {
        return new Estudiante();
    }
}
