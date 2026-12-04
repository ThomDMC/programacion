
public class semaforo {
    private String color;

    public semaforo(){
        color="rojo";

    }
    public String getColor(){
        return color;
    }
    public void setColor(String color){
        this.color =color;
    }
    public void mostrarSemaforo() {
        System.out.println(getColor());
    }
}
