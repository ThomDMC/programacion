package PUNTO;

public class Practica_1 {
    public static void main(String[] args) {
        //objetos puntos
        Punto p1=new Punto(3,4);
        Punto p2=new Punto(7,5);

        // distancia entre ambos
        double distanciaPuntos= p1.distancia(p2);

        System.out.println("la distancia entre los dos puntos es:"+distanciaPuntos);
        //objeto Circulo
        Circulo c1=new Circulo(1,1,2);
        System.out.println("===CIRCULO===");
        // area
        double areaCirculo= c1.calcularArea();
        System.out.println("Area:"+areaCirculo);
        //perimetro
        double perimetroCirclo= c1.perimetro();
        System.out.println("perimetro:"+perimetroCirclo);
        //distancia a uno de los dos puntos
        double distanciaPunto= c1.calcularDistanciaDesde(p1);
        System.out.printf("distacia referente a otro punto:%1.4f",distanciaPunto);
    }
}
