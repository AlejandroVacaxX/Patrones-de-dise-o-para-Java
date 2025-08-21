package ejercicio;

public class ServicioProxy implements ServicioUsuario {
    private final ServicioUsuario servicioUsuario;
    

    public ServicioProxy(ServicioUsuario s){
        this.servicioUsuario = s;
    }

    @Override
    public Usuario obtenerUsuarioPorId(int id) {
        long inicio = System.currentTimeMillis();
        Usuario usuario = servicioUsuario.obtenerUsuarioPorId(id);
        long fin  = System.currentTimeMillis();
        long duracion = fin - inicio;
        System.out.println("duracion" + duracion + "ms");
        return usuario;
    }
    
}
