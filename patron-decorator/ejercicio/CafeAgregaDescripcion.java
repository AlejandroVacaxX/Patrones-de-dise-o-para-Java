package ejercicio;

public class CafeAgregaDescripcion extends CafeDecorador {

    public CafeAgregaDescripcion(Cafe cafe) {
        super(cafe);
    }


    @Override
    public String getDescripcion(){
        return super.getDescripcion() + "con leche";

    }

    @Override
    public double getCosto(){
        return super.getCosto() + 3.0;
    }
    
}
