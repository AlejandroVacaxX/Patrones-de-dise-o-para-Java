package ejemplo;

public class ImagenProxy implements Imagen{

    private ImagenReal imagenReal;
    public String archivo;

    public ImagenProxy(String archivo) {
        this.archivo = archivo;
    }

    @Override
    public void mostrar(){
        if(imagenReal == null) this.imagenReal = new ImagenReal(archivo);
        
        //delegamos al objeto real
        this.imagenReal.mostrar();
    }
}
