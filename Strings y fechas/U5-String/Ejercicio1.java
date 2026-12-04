import java.util.Scanner;

public class Ejercicio1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nombre,apellido,apellido2;

        System.out.println("Nombre: ");
        nombre = sc.nextLine();
        System.out.println("Apellido: ");
        apellido = sc.nextLine();
        System.out.println("Apellido2: ");
        apellido2 = sc.nextLine();

        //Concatenar las tres cadenas
        String nombreCompleto = nombre + apellido + apellido2;
        
        //minusculas y mayusculas

        System.out.println("Minusculas: " + nombreCompleto.toLowerCase());
        System.out.println("Minusculas: " + nombreCompleto.toUpperCase());

        //longitud
        System.out.println("Longitud: "+ nombreCompleto.length());

        //dos primeros caracteres
        if (nombreCompleto.length() >= 2) {
                    System.out.println("Dos primeros: " + nombreCompleto.substring(0, 2));
        
                    // Dos últimos caracteres
                    System.out.println("Dos últimos: " +
                            nombreCompleto.substring(nombreCompleto.length() - 2));
                }

        // Número de apariciones del último carácter
        
        if(nombreCompleto.length()>0){
            char ultimo = nombreCompleto.charAt(nombreCompleto.length()-1);
            int contador = 0;
            for(int i=0;i<nombreCompleto.length();i++){
                if(nombreCompleto.charAt(i)==ultimo){
                    contador++;
                }
            }
            System.out.println("Ocurrencais del último caracter " + ultimo + "': "+contador);
            // Todas las ocurrencias del primer carácter en mayúsculas
             String primero = nombreCompleto.substring(0, 1);
             String conPrimeroMayus = nombreCompleto.replace(primero, primero.toUpperCase());
             System.out.println("Primer carácter en mayúsculas: " + conPrimeroMayus);
        }
        // Tres asteriscos por delante y por detrás
        System.out.println("Con asteriscos: ***" + nombreCompleto + "***");

        // Cadena invertida (solo se muestra)
        System.out.println("Invertida: " + new StringBuilder(nombreCompleto).reverse());

        sc.close();
    }
}