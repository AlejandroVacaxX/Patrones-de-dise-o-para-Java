package ejemplo;

public class Geminiman implements Clonable {
    
    private final String nombre;
    private Arma arma; //mutable
    private final Escudo escudo; //mutable
    private final Inteligencia inteligencia; //inmutable
    
    public Geminiman(String nombre, Arma arma, Escudo escudo, Inteligencia inteligencia) {
        this.nombre = nombre;
        this.arma = arma;
        this.escudo = escudo;
        this.inteligencia = inteligencia;
    }

    public void mostrarEstado() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Arma: " + arma.getTipo() + ", Potencia: " + arma.getPotencia());
        System.out.println("Escudo: Resistencia " + escudo.getResistencia());
        System.out.println("Inteligencia: Nivel " + inteligencia.getNivel());
        System.out.println("---------------------------");
    }

    public void dispararArma() {
        arma.disparar();
    }

    public void recibirDañoEscudo(int daño) {
        escudo.recibirImpacto(daño);
    }

    public void setArma(Arma arma) {

        this.arma = arma;
    }

    @Override
    public Clonable clonar() {
        String nombre = this.nombre;
        //para metodos clonables invocamos su metodo clonar
        //esto que hice se llama cast //casting
        Arma armacopia = (Arma)this.arma.clonar();
        Escudo escudoCopia = (Escudo)this.escudo.clonar();
        Inteligencia intelCopia = (Inteligencia)this.inteligencia.clonar();
        Geminiman geminimanCopia = new Geminiman(nombre, armacopia, escudoCopia, intelCopia);
        return geminimanCopia;
    }

    
    
}
