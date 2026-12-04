public class Main {

    public static void main(String[] args) {

        // Creamos una bombilla
        Bombilla b1 = new Bombilla();

        //Mostramos el estado inicial
        System.out.println("¿la bombilla luce?\n" + b1.estaLuciendo());

        //Pulsamos el interruptor de la bombilla
        b1.pulsaInterruptor();

        // Mostramos el estado
        System.out.println("¿La bombilla luce?\n" + b1.estaLuciendo());
        // Pulsamos el interruptor general
        Bombilla.pulsaInterruptorGeneral();

        // Mostramos el estado final
        System.out.println("¿La bombilla luce?\n" + b1.estaLuciendo());
    }
}
