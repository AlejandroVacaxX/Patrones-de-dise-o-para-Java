package ejercicio;

public class PagoPaypal implements EstrategiaPago{
    private final String email;

    public PagoPaypal(String email) {
        this.email = email;
    }
    @Override
    public void pagar(double monto) {
        System.out.println("Pagando $" + monto + " con PayPal a la cuenta: " + email);
    }
}
