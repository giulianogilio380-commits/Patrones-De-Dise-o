import java.util.List;

public class Main {
    public static void main(String[] args) {
        Sector deposito = new Sector("Depósito");
        Sector consultorio = new Sector("Consultorio");
        Sector laboratorio = new Sector("Laboratorio");

        deposito.entrada("GASA", 100);
        consultorio.salida("GASA", 15);
        laboratorio.salida("GASA", 20);

        RegistroInsumos registro = RegistroInsumos.getInstancia();
        System.out.println("Saldo GASA: " + registro.saldo("GASA"));
        List<Movimiento> movimientos = registro.historial();
        for (Movimiento movimiento : movimientos) {
            System.out.println(movimiento);
        }

        try {
            laboratorio.salida("GASA", 100);
        } catch (Exception e) {
            System.out.println("Rechazado: " + e.getMessage());
        }
    }
}
