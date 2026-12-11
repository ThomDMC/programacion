import java.util.Random;
import java.util.Scanner;


public class Main {

    static Scanner tec = new Scanner(System.in);
    static Random r=new Random();

    public static void main(String[] args) {
        ejercicio1();
        ejercicio2();
        ejercicio3();
        ejercicio4();
        ejercicio5();
        ejercicio6();
        repaso1();
        repaso2();
        repaso3();
        
        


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

    static void ejercicio4(){
        int[] vector = new int[10];
        int posMayor = 0;

        for(int i=0; i < vector.length;i++){
            vector[i]=r.nextInt(100)+1;
        }
        for(int i=0;i< vector.length;i++){
            System.out.println("Posicion "+(i+1)+": "+vector[i]);
            if(vector[i]> vector[posMayor]){
                posMayor=i;
            }
        }
        System.out.println("El mayor es " + vector[posMayor] + " y está en la posición " + posMayor);

    }

    static boolean esCapicua(int[] v) {
        int ini = 0, fin = v.length - 1;
        while (ini < fin) {
            if (v[ini] != v[fin]) return false;
            ini++;
            fin--;
        }
        return true;
    }

    static void ejercicio5() {
        int[] digitos = new int[5];
        for (int i = 0; i < digitos.length; i++) {
                digitos[i] = r.nextInt(10); // una sola cifra: 0 a 9
            }
            System.out.print("Vector generado: ");
            mostrar(digitos, digitos.length);
            System.out.print("Vector generado: ");
            mostrar(digitos, digitos.length);
            System.out.println(esCapicua(digitos) ? "Es capicúa" : "No es capicúa");
            int[] prueba = {1, 2, 3, 2, 1};
            System.out.print("Vector de prueba: ");
            mostrar(prueba, prueba.length);
           System.out.println(esCapicua(prueba) ? "Es capicúa" : "No es capicúa");

    }

    static void ejercicio6(){
        double[] tiempoEquipo = new double[10];

        for(int dorsal=1;dorsal<=100;dorsal ++){
            System.out.println("Marca del dorsal "+dorsal+" (minutos): ");
            double marca=r.nextDouble(10);
            int eqipo=(dorsal)%10;
            tiempoEquipo[eqipo]+=marca;
        }
        for (int i = 1; i < tiempoEquipo.length; i++) {
        System.out.println("Equipo " + i  + ": " + tiempoEquipo[i] + " minutos");
        }
        System.out.println("Equipo 10: "+ tiempoEquipo[0]+ " minutos.");
    }

    static void repaso1(){
        int[] vector = new int[50];
        int posicion= -1;

        for(int i=0;i<vector.length;i++){
            System.out.println("vector "+(i+1)+":");
            vector[i]=r.nextInt(10)+1;
        }
        for (int i = 0; i < vector.length && posicion == -1; i++) {
                if (vector[i] == 0) posicion = i;
            }
        if (posicion != -1) {
            System.out.println("El primer cero está en la posición " + posicion);
         } else {
            System.out.println("No hay ningún cero");
         }

    }

    static void repaso2() {
        int[] vector = new int[10];
        int cuantos = 0;
    
        for (int i = 0; i < vector.length; i++) {
            vector[i] = r.nextInt(1000)+1;
            System.out.print("vector[" + i + "]: "+vector[i]);
        }
        for (int i = 0; i < vector.length; i++) {
            if (vector[i] > 10) {
                System.out.println("Posición " + i + ": " + vector[i]);
                cuantos++;
            }
        }
        System.out.println("Hay " + cuantos + " elementos mayores que 10");
    }

    static void repaso3() {
        int[] p = new int[10];
        int[] v = new int[10];
        int j = 0;
    
        for (int i = 0; i < p.length; i++) {
            System.out.print("p[" + i + "]: ");
            p[i] = tec.nextInt();
        }
        System.out.print("P = ");
        mostrar(p, p.length);
        for (int i = 0; i < p.length; i++) {
            if (p[i] > 10) {
                v[j] = p[i];
                j++;
            }
        }
        System.out.print("V = ");
        mostrar(v, j);
    }

}
