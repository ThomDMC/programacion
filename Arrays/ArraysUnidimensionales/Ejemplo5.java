import java.util.Scanner;

public class Ejemplo5 {

    public static void main(String[] args) {
        Scanner tec = new Scanner(System.in);
        // contadores
        int suspensos = 0,
            aprobads = 0,
            matriculas = 0;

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
        for (int i = 0; i < nombres.length; i++) {
            System.out.println(nombres[i] + ": " + notas[i]);
        }

        //Mostrar loss aprobados
        System.out.println("\n--- Aprobados ---");
        for (int i = 0; i < nombres.length; i++) {
            if (notas[i] >= 5) System.out.println(nombres[i]);
        }

        //clasificar notas
        for (int i=0; i< nombres.length; i++){
            System.out.println(nombres[i]+": "+ notas[i]);
            if(notas[i]<5){
                suspensos++;
            }else{
                aprobads++;
                if(notas[i]==10)matriculas++;
            }
        }

        System.out.println("Alumnos suspensos: "+suspensos);
        System.out.println("Alumnos Aprovados: "+aprobads);
        System.out.println("Mareicula: "+ matriculas);
    }
    
}
