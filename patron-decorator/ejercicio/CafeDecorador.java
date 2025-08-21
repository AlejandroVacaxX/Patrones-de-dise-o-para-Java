package ejercicio;

public abstract class  CafeDecorador implements Cafe{

    public Cafe cafe;
    

    public CafeDecorador(Cafe cafe) {
        this.cafe = cafe;
    }

    @Override
    public String getDescripcion(){
        return cafe.getDescripcion();
    }

    @Override
    public double getCosto(){
        return cafe.getCosto();
    }

    
    
    
}
