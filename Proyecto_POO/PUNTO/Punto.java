package PUNTO;

public class Punto {

    // Atributos
    private double x;
    private double y;

    // Constructor sin parametros
    public Punto() {
        this.x = 0;
        this.y = 0;
    }

    // Constructor con dos parametros
    public Punto(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Getters
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    // Setters
    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    // Metodo para mostrar el punto
    public void mostrarPunto() {
        System.out.println("(" + x + ", " + y + ")");
    }

    // Distancia entre dos puntos
    public double distancia(Punto otro) {
        double distancia;

        distancia = Math.sqrt(
                Math.pow(this.x - otro.x, 2) +
                        Math.pow(this.y - otro.y, 2)
        );

        return distancia;
    }

    // Distancia al origen
    public double distancia() {
        double distancia;

        distancia = Math.sqrt(
                Math.pow(this.x, 2) +
                        Math.pow(this.y, 2)
        );

        return distancia;
    }
}
