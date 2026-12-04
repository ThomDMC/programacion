package PUNTO;

public class Circulo {
    //Atributos
    private Punto centro;
    private double radio;

    // Constructor con un Punto y un radio
    public Circulo(Punto centro,double radio){
        this.centro=centro;
        this.radio=radio;
    }

    //constreuctor sin parametros
    public Circulo(){
        this.centro=new Punto();
        this.radio=1;
    }

    //constructor de tres parámetros
    public Circulo(double x, double y, double radio){
        this.centro= new Punto(x,y);
        this.radio=radio;
    }

    //getters

    public Punto getCentro() {
        return centro;
    }
    public double getRadio(){
        return radio;
    }

    //calcular distancia

    public double calcularDistanciaDesde(Punto punto) {
        double distanciaCentro = centro.distancia(punto);
        return distanciaCentro - radio;
    }
    //calcular Area
    public double calcularArea(){
        return Math.PI * Math.pow(radio,2);
    }
    //calcular perimetro
    public double perimetro(){
        return 2*Math.PI*radio;
    }
}
