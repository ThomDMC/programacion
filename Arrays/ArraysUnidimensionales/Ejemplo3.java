import java.util.Random;

public class Ejemplo3 {

    public static void main(String[] args) {
	Random r=new Random();
	boolean[]vista =new boolean[10];
	int total =0,distintas=0;

	while(distintas <10){
	    int num=r.nextInt(1000);
		int terminacion =num % 10;
		total++;
		if(!vista[terminacion]){
		    vista[terminacion]=true;
			distintas++;
		}
	}
	System.out.println("Números generados hasta tener todas las terminaciones: " + total);	
    }
}