public class Bombilla {

    // Atributos
    private static boolean interruptorGeneral = false;
    private boolean interruptorBombilla = false;

    // Cambiar el estado de la bombilla

    public void pulsaInterruptor() {
        interruptorBombilla = !interruptorBombilla;
    }

    // Cambiar el interruptor general
    public static void pulsaInterruptorGeneral() {
        interruptorGeneral = !interruptorGeneral;
    }
// Comprobar si luce
    public boolean estaLuciendo() {
        return interruptorGeneral && interruptorBombilla;
    }
}
