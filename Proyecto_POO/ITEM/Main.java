
public class Main {
    public static void main(String[] args) {
        Item i1=new Item("uno");
        Item i2 = new Item("Dos");
        Item i3 = new Item("Tres");
//teo es mi padre
        System.out.println(i1.getNombre()+"("+i1.getIdentificador()+")");
        System.out.println(i2.getNombre()+"("+i2.getIdentificador()+")");
        System.out.println(i3.getNombre()+"("+i3.getIdentificador()+")");

    }
}
