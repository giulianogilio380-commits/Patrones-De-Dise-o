public class RegistroRecord implements ObservadorPuntuacion {
    private int maximo;
    public void actualizar(int puntos) {
        if (puntos > maximo) maximo = puntos;
        System.out.println("Récord histórico: " + maximo);
    }
}
