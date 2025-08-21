package ejemplo;

import java.util.Arrays;

public class EjemploApp {
    public static void main(String[] args) {
        int[] datos = {5, 2, 9, 1, 3};

        Contexto contexto = new Contexto();
        contexto.setEstrategiaOrdenamiento(new OrdenamientoBurbuja());
        contexto.ordenar(datos);
        System.out.println("datos" + Arrays.toString(datos));
        contexto.setEstrategiaOrdenamiento(new OrdenamientoInsercion());
        contexto.ordenar(datos);
        System.out.println("datos" + Arrays.toString(datos));
    }
}