public class Main {
    public static void main(String[] args) {
        AlmacenamientoTemp cache = AlmacenamientoTemp.getInstance();

        cache.almacenar("id-1", "Juan");
        cache.almacenar("id-2", "Ezequiel");
        cache.almacenar("id-3", "Emiliano");

        System.out.println("Valor de id-2: " + cache.recuperar("id-2"));
        System.out.println("¿Existe id-1?: " + cache.existencia("id-1"));

        cache.actualizar("id-2", "Leonardo");
        System.out.println("Valor actualizado: " + cache.recuperar("id-2"));

        cache.eliminar("id-3");
        System.out.println("¿Existe id-3?: " + cache.existencia("id-3"));
    }
}
