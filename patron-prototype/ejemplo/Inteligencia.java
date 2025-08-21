package ejemplo;
public class Inteligencia implements Clonable{
    private String nivel;

    public Inteligencia(String nivel) {
        this.nivel = nivel;
    }

    public String getNivel() {
        return nivel;
    }

    @Override
    public Clonable clonar() {
       //atributo inmutable
       String copianivel = this.nivel;
       Inteligencia inteliCopia = new Inteligencia(copianivel);
       return inteliCopia;
    }
    
}