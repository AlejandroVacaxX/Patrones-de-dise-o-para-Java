public abstract class NotificadorDecorador implements Notificador{
    //Una clase abstracta no se puede instanciar;
    private final Notificador notificador;

    //al recibir un objeto notificador volvemos al original
    //con esta nueva funcionalidad
    public NotificadorDecorador(Notificador notificador) {
        this.notificador = notificador;
    }

    @Override
    public void enviar(String mensaje) {
        //delegamos la llamada al metodo enviar del objeto notificador
       notificador.enviar(mensaje);
        
    }
}
