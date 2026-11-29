public class Main {
    public static void main(String[] args) {
        RegistroEnemigos registro = new RegistroEnemigos();
        registro.registrar("soldado", new CreadorSoldado());
        registro.registrar("drone", new CreadorDrone());

        Enemigo enemigo = registro.crear("soldado");
        enemigo.mostrarInformacion();

        enemigo = registro.crear("drone");
        enemigo.mostrarInformacion();
    }
}
