

public class NotificadorMedirTiempo extends NotificadorDecorador{

    public NotificadorMedirTiempo(Notificador notificador) {
        super(notificador);
    }

    @Override
    public void enviar(String mensaje){
        long inicio = System.nanoTime();

        long fin = System.nanoTime();
        System.out.println("[TIEMPO] Envío tomó " + (fin - inicio) / 1_000_000.0 + " ms");

        super.enviar(mensaje);
    }
    
}
