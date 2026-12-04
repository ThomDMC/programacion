
public class Item {
    private String nombre;
    private int identificador;
    static public int contador=0;

    public Item(String nombre){
        this.nombre=nombre;
        contador++;
        this.identificador=contador;
    }

    public int getIdentificador() {
        return identificador;
    }
    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setIdentificador(int identificador) {
        this.identificador = identificador;
    }
}
