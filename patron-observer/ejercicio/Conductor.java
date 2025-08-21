package ejercicio;

public class Conductor implements Observador{
    private final String nombre;

    public Conductor(String nombre) {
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