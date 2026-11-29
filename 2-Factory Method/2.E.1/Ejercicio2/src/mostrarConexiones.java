public abstract class mostrarConexiones {

    public abstract BaseDeDatos crearConexion();
    public void mostrarConexion(){
        BaseDeDatos Datos = crearConexion();
        Datos.abrirConexion();
    }

}
