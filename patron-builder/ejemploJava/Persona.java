package ejemploJava;

public class Persona {
    private final String nombre;
    private final String apellido;
    private final int edad;
    private final String ciudad;
    private final String profesion;

    // Constructor con todos los parámetros
    public Persona(String nombre, String apellido, int edad, String ciudad, String profesion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.ciudad = ciudad;
        this.profesion = profesion;
    }

    // si agregamos setter ahora podemos crear objetos vacios y luego llenarlo
    // objeto mutable
    // El patron builder se usa cuando tienes parametros opcionales
    // Es una entidad que es inmutable
    @Override // todo lo convierte a String
    public String toString() {
        return nombre + " " + apellido + "\n " + edad + " años \n" + profesion + " de " + ciudad;
    }

    public static PersonaBuilder toBuilder() {
        return new PersonaBuilder();
        /* 
                .addNombre(this.nombre)
                .addApellido(this.apellido)
                .addEdad(this.edad)
                .addCiudad(this.ciudad)
                .addProfesion(this.profesion);
        */
    }

    public static class PersonaBuilder {
        private String nombre;
        private String apellido;
        private int edad;
        private String ciudad;
        private String profesion;

        // todos son metodos recolectores
        // agregamos al buider los metodos para recolectar los datos
        public PersonaBuilder addNombre(String nombre) {
            this.nombre = nombre;
            // regresamos una instancia de si mismo porque queremos que haya encadenamiento
            return this;
        }

        public PersonaBuilder addApellido(String apellido) {
            this.apellido = apellido;
            // regresamos una instancia de si mismo porque queremos que haya encadenamiento
            return this;
        }

        public PersonaBuilder addEdad(int edad) {
            this.edad = edad;
            // regresamos una instancia de si mismo porque queremos que haya encadenamiento
            return this;
        }

        public PersonaBuilder addCiudad(String ciudad) {
            this.ciudad = ciudad;
            // regresamos una instancia de si mismo porque queremos que haya encadenamiento
            return this;
        }

        public PersonaBuilder addProfesion(String profesion) {
            this.profesion = profesion;
            // regresamos una instancia de si mismo porque queremos que haya encadenamiento
            return this;
        }

        public Persona build() {
            return new Persona(nombre, apellido, edad, ciudad, profesion);
        }
    }
}
