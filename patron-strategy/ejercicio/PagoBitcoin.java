package ejercicio;

public class PagoBitcoin implements EstrategiaPago{
    private final String walletAddress;

    public PagoBitcoin(String walletAddress) {
        this.walletAddress = walletAddress;
    }
    
    @Override
    public void pagar(double monto) {
        System.out.println("Pagando $" + monto + " con Bitcoin a la dirección: " + walletAddress);
    }
}
