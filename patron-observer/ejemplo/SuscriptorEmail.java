package ejemplo;
public class SuscriptorEmail implements Observador{
    private final String email;

    @Override
    public void actualizar(String noticia){
        enviarEmail(noticia);
    }
    public SuscriptorEmail(String email) {
        this.email = email;
    }

    public void enviarEmail(String noticia) {
        System.out.println("Enviando email a " + email + " con noticia: " + noticia);
    }
}
