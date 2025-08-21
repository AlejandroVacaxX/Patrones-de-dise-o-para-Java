package ejercicio;

public class AppEjercicio {
    public static void main(String[] args) {
       

        ServicioUsuario servicio = new ServicioProxy(new ServicioUsuarioReal());
        
        Usuario usuario1 = servicio.obtenerUsuarioPorId(10);    
        System.out.println(usuario1);

        Usuario usuario2 = servicio.obtenerUsuarioPorId(20);
        System.out.println(usuario2);
    }
}
