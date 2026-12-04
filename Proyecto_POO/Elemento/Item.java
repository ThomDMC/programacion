public class Item {

    private String nombre;
    private int identificador;

    private static int contador = 0;

    //constructor
    public Item(String nombre) {
        this.nombre = nombre;
        contador++;
        this.identificador = contador;
    }

    //Getters
    public int getIdentificador() {
        return identificador;
    }

    public String getNombre() {
        return nombre;
    }
}
