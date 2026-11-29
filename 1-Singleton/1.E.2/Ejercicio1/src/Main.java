public class Main {
    public static void main(String[] args) {
        ModuloPrestamos prestamos = new ModuloPrestamos();
        ModuloConsultas consultas = new ModuloConsultas();

        prestamos.mostrar();
        consultas.mostrar();

        // Se modifica desde un punto y se refleja en ambos módulos.
        ConfiguracionBiblioteca c = ConfiguracionBiblioteca.getInstancia();
        c.setNombre("Biblioteca San Martín");
        c.setMaximoLibros(7);
        c.setPlazoDevolucion(21);
        prestamos.mostrar();
        consultas.mostrar();

        // Comparación de identidad entre los objetos que usa CADA módulo.
        System.out.println("Ambos módulos usan el mismo objeto: "
                + (prestamos.getConfiguracion() == consultas.getConfiguracion()));

        // Validaciones.
        try { c.setMaximoLibros(0); } catch (IllegalArgumentException e) { System.out.println("Rechazado: " + e.getMessage()); }
        try { c.setNombre(" "); }     catch (IllegalArgumentException e) { System.out.println("Rechazado: " + e.getMessage()); }
    }
}
