package ejemplo;

public class Contexto {
    private EstrategiaOrdenamiento estrategiaOrdenamiento;

    public void setEstrategiaOrdenamiento(EstrategiaOrdenamiento estrategiaOrdenamiento) {
        this.estrategiaOrdenamiento = estrategiaOrdenamiento;
    }

    public void ordenar(int [] datos){
        this.estrategiaOrdenamiento.ordenar(datos);
    }
    
}
