public class ContadorClics implements ObservadorClic {
    private int cantidad;
    public void alHacerClic() {
        cantidad++;
        System.out.println("Clics registrados: " + cantidad);
    }
}
