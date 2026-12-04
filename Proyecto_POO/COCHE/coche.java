
public class coche {
    // Atributos
    private String modelo, color, matricula;
    private int ano_fabricacion;
    private String seguro;

    // Constuctor

    /*
    El constructor se encarga de inicializar los datos del coche.
    Por ejemplo:
    Coche c1 = new Coche("Seat Ibiza", "1234ABC");
     */
    public coche(final String modelo, final String matricula) {
        this.modelo = modelo;
        this.matricula = matricula;
    }

    public int getAno_fabricacion() {
        return ano_fabricacion;
    }

    public String getColor() {
        return color;
    }

    public String getMatricula() {
        return matricula;
    }

    //getter
    public String getModelo() {
        return modelo;
    }

    public String getSeguro() {
        return seguro;
    }

    //ahora hacemos el set

    public void imprimeCoche() {
        System.out.println("Modelo:" + modelo + "\ncolor:" + color);
    }

    //comprueba si la matricula es validad
    public boolean matriculaValida() {

        if (ano_fabricacion >= 2000) {
            return true;
        }

        return matricula.toUpperCase().matches("[0-9]{4}[B-PR-Z]{3}");
    }

    public void setAno_fabricacion(final int ano_fabricacion) {
        this.ano_fabricacion = ano_fabricacion;
    }

    public void setColor(final String color) {
        this.color = color;
    }

    public void setMatricula(final String matricula) {
        this.matricula = matricula;
    }

    public void setModelo(final String modelo) {
        this.modelo = modelo;
    }

    public void setSeguro(final String seguro) {
        this.seguro = seguro;
    }
}
