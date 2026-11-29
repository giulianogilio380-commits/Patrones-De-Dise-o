public class conexionSQLite extends mostrarConexiones{
    @Override
    public BaseDeDatos crearConexion(){
        return new SQLite();
    }
}
