public class AppEjemplo {
    public static void main(String[] args) {
        NotificadorEmail notificador = new NotificadorEmail();
        NotificadorValidacion notiVAL = new NotificadorValidacion(notificador);
        NotificadorEncriptar notiEncriptar = new NotificadorEncriptar(notiVAL);
        NotificadorMedirTiempo notiTiempo = new NotificadorMedirTiempo(notiEncriptar);
        //el objeto se implementa de abajo hacia arriba, lo primeor que hace es notiTiempo
        String mensaje = "Que pasa calabaza";
        notiTiempo.enviar(mensaje);
        
        /* 
        notiVAL.enviar(mensaje);
        notiEncriptar.enviar(mensaje);
        notiTiempo.enviar(mensaje);
        notificador.enviar(mensaje);
        */
        NotificadorEmail notificador2 = new NotificadorEmail();

        NotificadorMedirTiempo notiTiempo2 = new NotificadorMedirTiempo(notificador2);
        NotificadorEncriptar notiEncriptar2 = new NotificadorEncriptar(notiTiempo2);
        NotificadorValidacion notiVAL2 = new NotificadorValidacion(notiEncriptar2);
        notiVAL2.enviar(mensaje);
    }
}
