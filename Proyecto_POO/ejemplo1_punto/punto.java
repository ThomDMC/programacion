
public class punto {
    private double x=7;
    private double y=8;
    public double getx(){
        return x;
    }
    public double gety(){
        return y;
    }
    public void setx(double x){
        this.x=x;
    }
    public void sety(double y){
        this.y=y;
    }
    public void mostrarPunto() {
        System.out.println("(" + x + ", " + y + ")");
    }
}
