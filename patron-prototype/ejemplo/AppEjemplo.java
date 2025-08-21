package ejemplo;

public class AppEjemplo {
    public static void main(String[] args) {
        // Primer Geminiman
        Arma arma1 = new Arma("Cañón de energía", 80);
        Escudo escudo1 = new Escudo(100);
        Inteligencia inteligencia1 = new Inteligencia("Alta");
        Geminiman geminiman1 = new Geminiman("Geminiman 1", arma1, escudo1, inteligencia1);

        // Segunda copia de Geminiman (creada manualmente)
        /*
        Arma arma2 = new Arma("Cañón de energía", 80);
        Escudo escudo2 = new Escudo(100);
        Inteligencia inteligencia2 = new Inteligencia("Alta");
        Geminiman geminiman2 = new Geminiman("Geminiman 2", arma2, escudo2, inteligencia2);
         */
        Geminiman geminiman2 = (Geminiman)geminiman1.clonar();
        // Mostrar estados inicialesx
        geminiman1.mostrarEstado();
        geminiman2.mostrarEstado();

        // Geminiman 1 dispara y recibe daño
        geminiman1.dispararArma();
        geminiman1.recibirDañoEscudo(40);

        // Geminiman 2 dispara dos veces y recibe daño
        geminiman2.dispararArma();
        geminiman2.dispararArma();
        geminiman2.recibirDañoEscudo(20);

        // Mostrar estados después de acciones
        geminiman1.mostrarEstado();
        geminiman2.mostrarEstado();
    }
}