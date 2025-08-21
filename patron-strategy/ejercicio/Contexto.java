package ejercicio;

public class Contexto {
    private EstrategiaPago estrategiaPago;

    public void setEstrategiaPago(EstrategiaPago estrategiaPago) {
        this.estrategiaPago = estrategiaPago;
    }

    public void pagar(double datos){
        this.estrategiaPago.pagar(datos);
    }
}
