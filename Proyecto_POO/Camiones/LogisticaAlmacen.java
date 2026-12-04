public class LogisticaAlmacen {

    private int capacidad;
    private int contenedores;

    //constructor
    public LogisticaAlmacen(int capacidad, int contenedores) {
        this.capacidad = capacidad;
        this.contenedores = contenedores;
    }

    //Getters
    public int getcapacidad() {
        return capacidad;
    }

    public int getcontenedores() {
        return contenedores;
    }

    //metodos

    //meter un contenedor
    public void meterContenedor() {
        contenedores++;
    }

    //sacar un contenedor
    public void sacarcontenedor() {
        contenedores--;
    }

    // metodo para saber si hay epacio
    public boolean hayEspacio() {
        return capacidad > contenedores;
    }

    //metodo para saber si hay contenedores
    public boolean haycontenedores() {
        return contenedores > 0;
    }
}
