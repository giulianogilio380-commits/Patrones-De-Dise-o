public class Main {
    public static void main(String[] args) {
        Boton boton = new Boton();
        boton.suscribir(new VentanaPrincipal());
        ContadorClics contador = new ContadorClics();
        boton.suscribir(contador);
        boton.hacerClic();
        boton.hacerClic();
        boton.desuscribir(contador);
        boton.hacerClic();
    }
}
