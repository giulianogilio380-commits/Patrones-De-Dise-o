public abstract class CreadorPerfil {
    public abstract Perfil crearPerfil();

    public void mostrarPerfil() {
        Perfil perfil = crearPerfil();
        System.out.println("Rol: " + perfil.getRol());
        System.out.println("Permisos: " + perfil.getPermisos());
        System.out.println();
    }
}
