package ejemplo;

public interface Clonable {
    // el patron prototype se usa si se quiere crear un objeto mutable
    // no tiene sentido usarlo si se tiene objetos inmutable
    public Clonable clonar();
}
