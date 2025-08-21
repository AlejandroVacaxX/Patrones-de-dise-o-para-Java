package ejemplo;

// Supón que esta clase proviene de una biblioteca externa o es de código legado.
// Por lo tanto, NO puedes modificarla directamente.
// El patrón Proxy nos permite controlar su uso sin tocar su implementación.

public class ImagenReal implements Imagen {
    private final String archivo;

    public ImagenReal(String archivo) {
        this.archivo = archivo;
        cargarDesdeDisco();  // Simula carga costosa
    }

    private void cargarDesdeDisco() {
        System.out.println("Cargando imagen desde disco: " + archivo);
        try {
            Thread.sleep(3000); // Simula tiempo de carga
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public void mostrar() {
        System.out.println("Mostrando imagen: " + archivo);
        
    }
}
