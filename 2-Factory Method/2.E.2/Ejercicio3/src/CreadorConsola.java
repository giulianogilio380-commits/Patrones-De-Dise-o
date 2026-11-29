public class CreadorConsola extends CreadorAlerta {
    @Override
    public Alerta crearAlerta() {
        return new AlertaConsola();
    }
}
