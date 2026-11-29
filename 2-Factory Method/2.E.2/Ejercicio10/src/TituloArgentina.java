public class TituloArgentina implements Titulo {
    private final String codigo;
    private final String contenido;
    private final String firmaDigital;

    public TituloArgentina(String codigo, String contenido, String firmaDigital) {
        this.codigo = codigo;
        this.contenido = contenido;
        this.firmaDigital = firmaDigital;
    }

    @Override
    public String getCodigo() { return codigo; }

    @Override
    public void mostrar() {
        System.out.println("TITULO DE PROPIEDAD - ARGENTINA");
        System.out.println("Codigo notarial: " + codigo);
        System.out.println(contenido);
        System.out.println("Firma digital de demostracion: " + firmaDigital);
    }
}
