package ejercicio;
public class Metadatos {
    private String autor;
    private String fecha;

    public Metadatos(String autor, String fecha) {
        this.autor = autor;
        this.fecha = fecha;
    }

    public String getAutor() {
        return autor;
    }

    public String getFecha() {
        return fecha;
    }
}