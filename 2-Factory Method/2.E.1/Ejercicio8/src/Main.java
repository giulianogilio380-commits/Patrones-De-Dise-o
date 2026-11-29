public class Main {
    public static void main(String[] args) {
        // El servicio utiliza el creador recibido y no conoce las clases concretas.
        ServicioArchivos servicioZip = new ServicioArchivos(new crearZip());
        servicioZip.guardarComprimido("informe.pdf");

        ServicioArchivos servicioTar = new ServicioArchivos(new crearTar());
        servicioTar.guardarComprimido("fotos");

        ServicioArchivos servicioGz = new ServicioArchivos(new crearGz());
        servicioGz.guardarComprimido("registro.txt");
    }
}
