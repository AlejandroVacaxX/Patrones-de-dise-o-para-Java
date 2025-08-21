public class NotificadorEncriptar extends NotificadorDecorador {

    public NotificadorEncriptar(Notificador notificador) {
        super(notificador);
    }

    @Override
    public void enviar(String mensaje){
        String mensajeEncriptado = new StringBuilder(mensaje).reverse().toString();
        super.enviar(mensajeEncriptado);
    }
}
