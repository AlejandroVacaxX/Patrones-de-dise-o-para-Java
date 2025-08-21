package ejercicio;

public class ServicioUsuarioReal implements ServicioUsuario {
    @Override
    public Usuario obtenerUsuarioPorId(int id) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        String nombre = "Usuario #" + id;
        return new Usuario(id, nombre);
    }
}
