public class Main {

    public static void main(String[] args) {


        CreadorDocumento creadorTexto = new CreadorTextoPlano();
        CreadorDocumento creadorEnriquecido = new CreadorDocumentoEnriquecido();

        System.out.println("=== Documento de texto plano ===");
        creadorTexto.abrirDocumento();

        System.out.println();

        System.out.println("=== Documento enriquecido ===");
        creadorEnriquecido.abrirDocumento();
    }
}
