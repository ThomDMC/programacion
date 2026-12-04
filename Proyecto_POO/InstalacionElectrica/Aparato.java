public class Aparato {

    private int potencia;
    private boolean encendido;
    private static int consumoTotal = 0;

    //constructor
    public Aparato(int potencia) {
        this.potencia = potencia;
        this.encendido = false;
    }

    //metodo encender

    public void encender() {
        if (!encendido) {
            encendido = true;
            consumoTotal += this.potencia;
        }
    }
//metodo apagar
    public void apagar() {
        if (encendido) {
            encendido = false;
            consumoTotal -= this.potencia;
        }
    }

    public static int getConsumoTotal() {
        return consumoTotal;
    }
}
