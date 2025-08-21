package ejercicio;

public class CafeSimple implements Cafe{
    private String descripcion;
    private double costo;

    
    public CafeSimple() {
        // Paso 1: Café simple
        this.descripcion = "Café simple";
        this.costo = 20.0;

        // Paso 2: Agregar leche
        descripcion += ", con leche";
        costo += 5.0;

        // Paso 3: Agregar canela
        descripcion += ", con canela";
        costo += 3.0;
    }
    
    @Override
    public String getDescripcion() {
        return descripcion;
    }

    
    @Override
    public double getCosto() {
        return costo;
    }
}

