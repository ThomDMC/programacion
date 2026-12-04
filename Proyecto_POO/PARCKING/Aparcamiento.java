public class Aparcamiento {

    private int capacidad,
        coches = 0;

    //constructor
    public Aparcamiento(int capacidad) {
        this.capacidad = capacidad;
    }

    //Getters

    public int getCapacidad() {
        return capacidad;
    }

    public int dimeOcupados() {
        return coches;
    }

    public int dimeCapacidad() {
        return capacidad;
    }

    public boolean hayHueco() {
        return capacidad > coches;
    }

    public boolean hayCoches() {
        return coches > 0;
    }

    public void aparcar() {
        coches++;
    }

    public void sacar() {
        coches--;
    }

    @Override
    public String toString() {
        return (
            "EN el parking hay " +
            capacidad +
            "Plazas, " +
            coches +
            " coches " +
            (capacidad - coches) +
            " huecos:"
        );
    }
}
