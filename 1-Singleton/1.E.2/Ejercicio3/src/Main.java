public class Main {
    public static void main(String[] args) {
        PantallaPersonal personal = new PantallaPersonal();
        PantallaConsulta consulta = new PantallaConsulta();

        personal.agregar(new Libro("L01", "Java básico", "Ana Pérez", 4));
        personal.agregar(new Libro("L02", "Patrones de diseño", "Luis Díaz", 2));

        System.out.println("Catálogo desde la pantalla de consulta:");
        consulta.mostrar();

        personal.actualizarEjemplares("L01", 6);
        System.out.println("Catálogo después de actualizar los ejemplares:");
        consulta.mostrar();

        System.out.println("Búsqueda por título o autor: "
                + Catalogo.getInstancia().buscar("java"));
    }
}
