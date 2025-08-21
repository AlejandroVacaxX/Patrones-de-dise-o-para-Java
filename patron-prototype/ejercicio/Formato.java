package ejercicio;
public class Formato {
    private String tipo;
    private String version;

    public Formato(String tipo, String version) {
        this.tipo = tipo;
        this.version = version;
    }

    public String getTipo() {
        return tipo;
    }

    public String getVersion() {
        return version;
    }
}