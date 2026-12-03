import java.util.Scanner;

public class Basico {

    public static void main(String[] args) {
        Scanner tec = new Scanner(System.in);
        int buscar, posicion, suma, min, max;
        int[] miArray = new int[10];
        leerArray(miArray, tec);
        escribirArray(miArray);
        buscar = 4;
        posicion = buscar(miArray, buscar);
        if (posicion != -1) {
            System.out.println(
                "El elemento " + buscar + " está en la posición " + posicion
            );
        } else {
            System.out.println("No esta");
        }

        suma = sumar(miArray);
        System.out.println("La suma de los elementos es: " + suma);
        System.out.println("El promedio es: " + (double) suma / miArray.length);
        min = minimo(miArray);
        max = maximo(miArray);

        System.out.println(
            "El máximo valor es " + max + "\ny el mínimo: " + min
        );
        escribirCon(miArray, "--");
        System.out.println(arrayComoString(miArray));
    }

    public static void leerArray(int[] a, Scanner tec) {
        for (int i = 0; i < a.length; i++) {
            System.out.println("Elemnto " + i + ": ");
            a[i] = tec.nextInt();
        }
    }

    public static void escribirArray(int[] a) {
        for (int i = 0; i < a.length; i++) {
            System.out.println("a[" + i + "] =" + a[i]);
        }
    }

    public static int buscar(int[] a, int valor) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == valor) return i;
        }
        return -1;
    }

    public static int sumar(int[] a) {
        int s = 0;
        for (int i=0;i<a.length;i++){
            s+=a[i];
        }
        return s;
    }

    public static int minimo(int[] a) {
        int m = a[0];
        for (int i = 1; i < a.length; i++) if (a[i] < m) m = a[i];
        return m;
    }

    public static int maximo(int[] a) {
        int m = a[0];
        for (int i = 1; i < a.length; i++) if (a[i] > m) m = a[i];
        return m;
    }

    public static void escribirCon(int[] a, String separador){
        for (int i = 0; i < a.length; i++){
            System.out.print(a[i]);
            if (i < a.length - 1) System.out.print(separador);
                   
        }
        System.out.println();
    }

    public static String arrayComoString(int[] a) {
            String s = "[";
            for (int i = 0; i < a.length; i++) {
                s += a[i];
                if (i < a.length - 1) s += ", ";
            }
            return s + "]";
        }
}
