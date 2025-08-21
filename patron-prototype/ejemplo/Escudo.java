package ejemplo;
public class Escudo implements Clonable{
    private int resistencia;

    public Escudo(int resistencia) {
        this.resistencia = resistencia;
    }

    public int getResistencia() {
        return resistencia;
    }

    // Recibe daño y disminuye resistencia
    public void recibirImpacto(int daño) {
        resistencia -= daño;
        if (resistencia < 0) resistencia = 0;
        System.out.println("Escudo recibió " + daño + " de daño. Resistencia restante: " + resistencia);
    }

    @Override
    public Clonable clonar() {
        //esto se hace para objetos mutables -w
        int resistenciaCopia = Integer.valueOf(resistencia);
        Escudo escudoCopia = new Escudo(resistenciaCopia);
        return escudoCopia;
    }
    
}