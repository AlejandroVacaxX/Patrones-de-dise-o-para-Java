package ejercicio;

public class Policia implements Observador{
    private final String nombre;

    public Policia(String nombre) {
        this.nombre = nombre;
    }
    
    @Override
    public void actualizar(String evento){
        alertar(evento);
    }
    public void alertar(String mensaje) {
        System.out.println(nombre + " ha recibido una alerta: " + mensaje);
    }
}
