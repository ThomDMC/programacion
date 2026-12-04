
public class Main {

    public static void main(String[] args) {

        // Creamos un aparcamiento de 5 plazas
        Aparcamiento parking = new Aparcamiento(5);

        // Creamos una puerta asociada al aparcamiento
        Puerta puerta = new Puerta(parking);

        // Entran tres coches
        puerta.entrarCoche();
        puerta.entrarCoche();
        puerta.entrarCoche();

        // Mostramos el estado del aparcamiento
        System.out.println(parking);

        // Sale un coche
        puerta.salirCoche();

        // Mostramos el estado actualizado
        System.out.println(puerta);
    }
}
