import java.util.Scanner;

public class Ejemplo1 {

    public static void main(String[] args) {
        Scanner tec = new Scanner(System.in);
        double[] alumnos = new double[15];
        double suma = 0,
            media;
        int contador = 0;

        for (int i = 0; i < alumnos.length; i++) {
            System.out.print("alumno " + (i+1) + ": ");
            alumnos[i] = tec.nextDouble();
            do {
                if (alumnos[i] < 0 || alumnos[i] > 10) System.out.println(
                    "Error: introduce un número entre 0 y 10"
                );
                alumnos[i] = tec.nextDouble();
            } while (alumnos[i] < 0 || alumnos[i] > 10);
            suma += alumnos[i];
        }

        media=suma/alumnos.length;
        for(int i=0;i < alumnos.length;i++){
            if(alumnos[i]>media) contador++;
        }
        System.out.println("La media es " + media);
        System.out.println("Notas por encima de la media: " + contador);
    }
}
