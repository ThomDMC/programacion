public class Elemento{
    private String nombre;
    public static int contador=0;

    //cnstructor
    public Elemento(String nombre){
        this.nombre=nombre;
        contador++;
    }

    public static int numeroDeElementos(){
        return contador;
        
    }

    public String getNombre(){
        return nombre;
    }
}