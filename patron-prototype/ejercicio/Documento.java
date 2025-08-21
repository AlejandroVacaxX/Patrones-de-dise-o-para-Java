package ejercicio;
public class Documento {
    private String titulo;
    private Contenido contenido;
    private Metadatos metadatos;
    private Formato formato;

    public Documento(String titulo, Contenido contenido, Metadatos metadatos, Formato formato) {
        this.titulo = titulo;
        this.contenido = contenido;
        this.metadatos = metadatos;
        this.formato = formato;
    }

    public void mostrarInfo() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + metadatos.getAutor());
        System.out.println("Fecha: " + metadatos.getFecha());
        System.out.println("Formato: " + formato.getTipo() + " v" + formato.getVersion());
        System.out.println("Contenido: " + contenido.getTexto());
        System.out.println("-------------------------");
    }

    public void modificarContenido(String nuevoTexto) {
        contenido.setTexto(nuevoTexto);
    }
}