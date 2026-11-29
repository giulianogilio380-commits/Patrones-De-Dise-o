import java.util.List;

public class Docente implements Perfil {
    @Override
    public String getRol() {
        return "Docente";
    }

    @Override
    public List<String> getPermisos() {
        return List.of("Consultar cursos", "Publicar material", "Ver estudiantes");
    }
}
