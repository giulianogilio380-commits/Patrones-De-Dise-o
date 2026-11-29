public class Main {
    public static void main(String[] args) throws Exception {
        GestorArchivos local = new GestorArchivos(new CreadorLocal("archivos_locales"));
        local.guardarArchivo("foto.txt", "Archivo multimedia guardado localmente.");
        local.mostrarArchivo("foto.txt");

        System.out.println();

        GestorArchivos nube = new GestorArchivos(new CreadorNube("Nube universitaria"));
        nube.guardarArchivo("video.txt", "Archivo guardado en la nube simulada.");
        nube.mostrarArchivo("video.txt");
    }
}
