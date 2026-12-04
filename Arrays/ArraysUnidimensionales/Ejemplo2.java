import java.util.Scanner;

public class Ejemplo2 {

    public static void main(String[] args) {
        Scanner tec = new Scanner(System.in);
        int[] ventas = new int[3];
        int dep;
        System.out.println(
            "Departamento de la venta (1, 2 o 3; 0 para acabar): "
        );
        dep = tec.nextInt();
        while (dep != 0) {
            if (dep >= 1 && dep <= 3) {
                ventas[dep - 1]++;
            }else{
                System.out.println("departamento no válido");
            }
            System.out.print("Departamento de la venta (1, 2 o 3; 0 para acabar): ");
                dep = tec.nextInt();
        }
        for(int i=0;i<ventas.length;i++){
            System.out.println("Departamento "+ (i+1)+ ": "+ventas[i]+ " ventas");
        }
    }
}
