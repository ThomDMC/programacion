import java.util.Scanner;

public class Ejemplo4 {

    public static void main(String[] args) {
        Scanner tec = new Scanner(System.in);
        String[] nombres = new String[15];
        double[] notas = new double[15];

        //Leer Arrays
        for (int i = 0; i < nombres.length; i++) {
            System.out.print("Nombre del alumno " + (i + 1) + ": ");
            nombres[i] = tec.next();
            System.out.print("Nota de " + nombres[i] + ": ");
            notas[i] = tec.nextDouble();
        }

        //Mostar nombre y nota
        System.out.println("\n--- Notas ---");
        for(int i=0; i< nombres.length;i++){
            System.out.println(nombres[i] + ": "+ notas[i]);
        }

        //Mostrar loss aprobados
        System.out.println("\n--- Aprobados ---");
        for (int i = 0; i < nombres.length; i++) {
            if (notas[i]>= 5) System.out.println(nombres[i]);
        }
    }
}