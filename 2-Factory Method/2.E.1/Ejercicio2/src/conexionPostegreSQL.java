public class conexionPostegreSQL extends mostrarConexiones {
    @Override
    public BaseDeDatos crearConexion(){
        return new PostegreSQL();
    }
}
