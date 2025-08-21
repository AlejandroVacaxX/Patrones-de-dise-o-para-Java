package ejercicioJava;

public class PerfilUsuario {
    private String nombre;
    private Integer edad;
    private String biografia;
    private Direccion direccion;

    public PerfilUsuario(String nombre, Integer edad, String biografia, Direccion direccion) {
        this.nombre = nombre;
        this.edad = edad;
        this.biografia = biografia;
        this.direccion = direccion;
    }
    public static PerfilUsuarioBuilder build(){
        return new PerfilUsuarioBuilder();
    }
    public static  class PerfilUsuarioBuilder{
        private String nombre;
        private Integer edad;
        private String biografia;
        private Direccion direccion;

        public PerfilUsuarioBuilder addNombre(String nombre) {
        this.nombre = nombre;
        // regresamos una instancia de si mismo porque queremos que haya encadenamiento
        return this;
    }
    public PerfilUsuarioBuilder adEdad(int edad) {
        this.edad = edad;
        // regresamos una instancia de si mismo porque queremos que haya encadenamiento
        return this;
    }
    public PerfilUsuarioBuilder addBiografia(String bio) {
        this.biografia = bio;
        // regresamos una instancia de si mismo porque queremos que haya encadenamiento
        return this;
    }
    public PerfilUsuarioBuilder addDireccion(Direccion direccion) {
        this.direccion = direccion;
        // regresamos una instancia de si mismo porque queremos que haya encadenamiento
        return this;
    }


    public PerfilUsuario build(){
        return new PerfilUsuario(nombre,edad,biografia,direccion);
    }

    }
   
    @Override
    public String toString() {
        return "Perfil de Usuario: \n" +
               "- Nombre: " + (nombre != null ? nombre : "(no definido)") + "\n" +
               "- Edad: " + (edad != null ? edad : "(no definida)") + "\n" +
               "- Bio: " + (biografia != null ? biografia : "(vacía)") + "\n" +
               "- Dirección: " + (direccion != null ? direccion : "(sin dirección)");
    }
}

