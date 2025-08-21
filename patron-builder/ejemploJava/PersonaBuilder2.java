package ejemploJava;


public class PersonaBuilder2 {
    private String nombre;
    private String apellido;
    private int edad;
    private String ciudad;
    private String profesion;
    //todos son metodos recolectores
    //agregamos al buider los metodos para recolectar los datos
    public PersonaBuilder2 addNombre(String nombre){
        this.nombre = nombre;
        //regresamos una instancia de si mismo porque queremos que haya encadenamiento
        return this;
    }
    public PersonaBuilder2 addApellido(String apellido){
        this.apellido = apellido;
        //regresamos una instancia de si mismo porque queremos que haya encadenamiento
        return this;
    }
    public PersonaBuilder2 addEdad(int edad){
        this.edad = edad;
        //regresamos una instancia de si mismo porque queremos que haya encadenamiento
        return this;
    }
    public PersonaBuilder2 addCiudad(String ciudad){
        this.ciudad = ciudad;
        //regresamos una instancia de si mismo porque queremos que haya encadenamiento
        return this;
    }
     public PersonaBuilder2 addProfesion(String profesion){
        this.profesion = profesion;
        //regresamos una instancia de si mismo porque queremos que haya encadenamiento
        return this;
    }


    public Persona build(){
        return new Persona(nombre,apellido,edad,ciudad,profesion);
    }
}
