public class Puerta {

    /*
    atributo cuyo tipo es otra clase
    Esto significa que un objeto Puerta tendrá una referencia a un objeto Aparcamiento.
    */

    Aparcamiento parking;

    // constructor
    public Puerta(Aparcamiento parking) {
        this.parking = parking;
    }
    // entra un coche
    public void entrarCoche(){
    if(parking.hayHueco()){
        System.out.println("Puerta abierto, pase");
        parking.aparcar();
        
    }else{
        System.out.println("Está lleno");
    }
    
    }

    public void salirCoche(){
        if(parking.hayCoches()){
            System.out.println("Puerta abierta, pase");
            parking.sacar();
        }
    }

    @Override 
    public String toString(){
        return parking.toString();
    }
}
