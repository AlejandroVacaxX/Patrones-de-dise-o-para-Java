package ejemplo;

public class AppEjemplo {
    public static void main(String[] args) {
        // Esta clase Imagen debería ser reemplazada por una implementación proxy.
        // El Main no debe saber si está usando la imagen real o un proxy.
        
        //usamos la interfaz y la implementacion para inizializar
        Imagen imagen = new ImagenProxy("foto1.png");

        System.out.println("Imagen creada. Aún no se ha cargado.\n");

        System.out.println("Primera llamada a mostrar():");
        imagen.mostrar();

        System.out.println("\nSegunda llamada a mostrar():");
        imagen.mostrar();
    }
}
