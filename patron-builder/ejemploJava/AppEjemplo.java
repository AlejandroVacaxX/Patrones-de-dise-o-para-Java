package ejemploJava;


public class AppEjemplo {
    public static void main(String[] args) {
        // Usando el Builder para crear la Persona
        Persona persona = Persona.toBuilder().addNombre("Alejandro")
                                 .addApellido("Vaca")
                                 .addCiudad("CDMX").build();
        System.out.println(persona);
    }
}
