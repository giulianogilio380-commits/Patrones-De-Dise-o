public class TituloChile implements Titulo {
    private final String codigo;
    private final String contenido;
    private final String firmaDigital;

    public TituloChile(String codigo, String contenido, String firmaDigital) {
        this.codigo = codigo;
        this.contenido = contenido;
        this.firmaDigital = firmaDigital;
    }

    @Override
    public String getCodigo() { return codigo; }

    @Override
    public void mostrar() {
        System.out.println("TITULO DE PROPIEDAD - CHILE");
        System.out.println("Codigo registral: " + codigo);
        System.out.println(contenido);
        System.out.println("Firma digital de demostracion: " + firmaDigital);
    }
}
