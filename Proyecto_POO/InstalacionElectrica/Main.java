public class Main {

    public static void main(String[] args) {

        Aparato bombilla = new Aparato(100);
        Aparato radiador = new Aparato(2000);
        Aparato plancha = new Aparato(1200);

        System.out.println("Consumo inicial: "
                + Aparato.getConsumoTotal() + " W");

        bombilla.encender();
        plancha.encender();

        System.out.println("Segundo consumo: "
                + Aparato.getConsumoTotal() + " W");

        plancha.apagar();
        radiador.encender();

        System.out.println("Tercer consumo: "
                + Aparato.getConsumoTotal() + " W");
    }
}