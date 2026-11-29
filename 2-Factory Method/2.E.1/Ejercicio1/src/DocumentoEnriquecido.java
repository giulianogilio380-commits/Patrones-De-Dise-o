public class DocumentoEnriquecido implements Documento {

    @Override
    public void abrir() {
        System.out.println("Abriendo documento enriquecido...");
        System.out.println("Contenido: Este documento permite texto con formato.");
    }
}
