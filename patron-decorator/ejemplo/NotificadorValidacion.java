public class NotificadorValidacion extends NotificadorDecorador{

    public NotificadorValidacion(Notificador notificador) {
        super(notificador);
    }

    @Override
    public void enviar(String mensaje) {
        // Validación
        if (mensaje == null || mensaje.trim().isEmpty()) {
            System.out.println("[ERROR] Mensaje vacío. Cancelado.");
            return;
        }
        //ahora devuelve el mensaje validado 😎
        super.enviar(mensaje);
    }
    
}
