package ejemplo;
public class Arma implements Clonable{

    private final String tipo; //inmutable
    private int potencia; //mutable
//clonable
//   |
// arma

    @Override
    public Clonable clonar() {
        //creamos una copia del arma
        String tipoCopia = this.tipo;
        //creamos una copia del numero
        int potenciaCopia = Integer.valueOf(potencia);
        Arma armacopia = new Arma(tipoCopia, potenciaCopia);
        return armacopia;
    }
    

    public Arma(String tipo, int potencia) {
        this.tipo = tipo;
        this.potencia = potencia;
    }

    public String getTipo() {
        return tipo;
    }

    public int getPotencia() {
        return potencia;
    }

    // Dispara y reduce potencia en 10 (por ejemplo)
    public void disparar() {
        if (potencia > 0) {
            potencia -= 10;
            if (potencia < 0) potencia = 0;
            System.out.println("Disparando " + tipo + ". Potencia restante: " + potencia);
        } else {
            System.out.println(tipo + " sin potencia para disparar.");
        }
    }
}