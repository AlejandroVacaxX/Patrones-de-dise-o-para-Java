package ejercicio;

import java.util.ArrayList;
import java.util.List;

public class ReporteTrafico {
    private final List <Observador> observadores = new ArrayList<>();
    public void agregar(Observador observador){
        this.observadores.add(observador);
    }
    public void remover(Observador observador){
        this.observadores.remove(observador);
    }
    public void notificar(String evento){
        //por cada observador tenemos que invocar su actualizacion
        for (Observador observadorActual : this.observadores) {
            observadorActual.actualizar(evento);
        }
    }
   
}
