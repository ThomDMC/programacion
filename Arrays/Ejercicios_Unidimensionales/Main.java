import java.util.Random;
import java.util.Scanner;


public class Main {

    static Scanner tec = new Scanner(System.in);
    static Random r=new Random();

    public static void main(String[] args) {
        ejercicio1();
    }

    static void mostrar(int[] v, int n) {
        System.out.print("[");
        for (int i = 0; i < n; i++) {
            System.out.print(v[i]);
            if (i < n - 1) System.out.print(", ");
        }
        System.out.println("]");
    }

    static void ejercicio1() {
        int[] vector = new int[10];
        int n,
            suma = 0;

        //LECTOR DE ARRAY
        for (int i = 0; i < vector.length; i++) {
            System.out.println("vector " + (i + 1) + ": ");
            vector[i] = tec.nextInt();
        }

        //CANTIDAD DE ELEMENTOS PARA SUMAR
        do {
            System.out.println("indique cuantos elementos quiere sumar: ");
            n = tec.nextInt();
            if (n < 1 || n > vector.length) {
                System.out.println("el numero tienes que estar entre 1 y 10:");
                n = tec.nextInt();
            }
        } while (n < 1 || n > vector.length);

        //SUMA DE VECTORES
        for (int i = 0; i < n; i++) {
            suma += vector[i];
        }

        //MOSTRAR SUMA
        System.out.println("suma de vectores: " + suma);

        //MOSTRAR ARRAY

        for (int i = 0; i < n; i++) {
            System.out.println("vectores " + (i + 1) + ": " + vector[i]);
        }
    }

    static void ejercicio2() {
        int[] origen = { 10, 25, 26, 40, 37, 45, 90, 76, 78, 81, 58, 32 };
        int[] destino = new int[origen.length];
        int j = 0;
        System.out.println("Posiciones de los elementos pares: ");
        for (int i = 0; i < origen.length; i++) {
            if (origen[i] % 2 == 0) {
                System.out.println("poscion " + i + "->" + origen[i]);
            }
        }

        for (int i = 0; i < origen.length; i++) {
            if (origen[i] % 2 == 0 && origen[i] > 25) {
                destino[j] = origen[i];
                j++;
            }
        }
        System.out.print("origen:  ");
        mostrar(origen, origen.length);
        System.out.print("destino: ");
        mostrar(destino, j);
    }

    static void ejercicio3(){
        int[] numeros=new int[10]; 

        for(int i=0;i<numeros.length;i++){
            System.out.println("numero "+(i+1)+": ");
            numeros[i]=r.nextInt(1,100);
        }

        for(int i=numeros.length-1;i>=0;i--){
            System.out.println("numero "+ (i+1)+": "+numeros[i]);
        }
    }

    static
}
