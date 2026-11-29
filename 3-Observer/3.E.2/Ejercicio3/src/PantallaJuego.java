public class PantallaJuego implements ObservadorPuntuacion {
    public void actualizar(int puntos) {
        System.out.println("Puntuación en pantalla: " + puntos);
    }
}
