public enum ControladorHardware {
    INSTANCIA;
    private boolean disponible=true;
    private String estado="En espera";
    public static ControladorHardware getInstancia(){return INSTANCIA;}
    public synchronized boolean estaDisponible(){return disponible;}
    public synchronized void enviarComando(String comando){
        if(!disponible)throw new IllegalStateException("Dispositivo ocupado");
        disponible=false;
        try { System.out.println("Comando enviado al puerto serial: "+comando); estado="Ejecutando: "+comando; }
        finally { disponible=true; }
    }
    public synchronized String leerEstado(){return estado;}
}
