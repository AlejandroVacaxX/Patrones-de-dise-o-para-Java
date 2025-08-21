package ejercicioJava;

public class AppEjercicio {
    public static void main(String[] args) {
        // Crear dirección con constructor completo
        Direccion direccion = new Direccion(
            "Avenida Siempre Viva 742",
            "Springfield",
            "Estados Unidos"
        );

        
        PerfilUsuario perfilUsuario = PerfilUsuario.build().addNombre("Alejandro")
                                 .build();
        System.out.println(perfilUsuario);

        System.out.println("PERFIL:");
        System.out.println(perfilUsuario);
    }
}

