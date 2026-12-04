package PUNTO;

public class puntoPrueba {
    public static void main(String[] args) {

        // Creamos los tres primeros puntos
        Punto p1 = new Punto();

        Punto p2 = new Punto(5, 3);

        Punto p3 = new Punto(2, -1);

        // Calculamos el punto medio
        double xMedio = (p2.getX() + p3.getX()) / 2;

        double yMedio = (p2.getY() + p3.getY()) / 2;

        // Creamos el cuarto punto
        Punto p4 = new Punto(xMedio, yMedio);

        // Mostramos los cuatro puntos
        System.out.println("Punto 1:");
        p1.mostrarPunto();

        System.out.println("Punto 2:");
        p2.mostrarPunto();

        System.out.println("Punto 3:");
        p3.mostrarPunto();

        System.out.println("Punto 4 (punto medio):");
        p4.mostrarPunto();

        // Distancia entre el segundo y tercer punto
        System.out.println("Distancia entre P2 y P3: "
                + p2.distancia(p3));

        // Creamos un punto en (4,3)
        Punto p5 = new Punto(4, 3);

        // Mostramos su distancia al origen
        System.out.println("Distancia de P5 al origen: "
                + p5.distancia());
    }
}
