package ejercicio;

public class EjercicioApp {
    public static void main(String[] args) {
        double pago = 1500.0;
        Contexto contexto = new Contexto();
        
        contexto.setEstrategiaPago(new PagoBitcoin("1A2B3C4D5E6F7G8H9I0J"));
        contexto.pagar(pago);
        
        // cambi de setter
       contexto.setEstrategiaPago(new PagoPaypal("alejandrovaca@gmail.com"));
       contexto.pagar(pago);
       
        //tercer cambio de estrategia
       contexto.setEstrategiaPago(new PagoTarjeta("24222424"));
       contexto.pagar(pago);
       
    }
}
