package ejemplo;
public class AppEjemplo {
    public static void main(String[] args) {
        SistemaNoticias sistema = new SistemaNoticias();

        SuscriptorEmail suscriptorEmail = new SuscriptorEmail("vaca@gmail");
        SuscriptorSMS suscriptorSMS = new SuscriptorSMS("23414333");
        sistema.agregar(suscriptorSMS);
        sistema.agregar(suscriptorEmail);
        sistema.nuevaNoticia("actuqlizacion");
    }
}
