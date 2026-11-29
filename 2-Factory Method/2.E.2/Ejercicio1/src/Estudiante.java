import java.util.List;

public class Estudiante implements Perfil {
    @Override
    public String getRol() {
        return "Estudiante";
    }

    @Override
    public List<String> getPermisos() {
        return List.of("Consultar cursos", "Inscribirse a materias");
    }
}
