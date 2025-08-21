package ejemplo;

public class SuscriptorSMS implements Observador{
    private final String telefono;

    @Override
    public void actualizar(String noticia){
        enviarSMS(noticia);
    }
    public SuscriptorSMS(String telefono) {
        this.telefono = telefono;
    }
    
    public void enviarSMS(String noticia) {
        System.out.println("Enviando SMS a " + telefono + " con noticia: " + noticia);
    }
    
}
