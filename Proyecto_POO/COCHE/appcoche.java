
public class appcoche {

    public static void main(String[] args) {

        // Creamos dos coches
        coche c1 = new coche("Seat Ibiza", "1234ABC");
        coche c2 = new coche("BMW Serie 1", "5678DEF");

        // Modificamos los atributos
        c1.setColor("Rojo");
        c1.setAno_fabricacion(2020);
        c1.setSeguro("Todo riesgo");

        c2.setColor("Negro");
        c2.setAno_fabricacion(2022);
        c2.setSeguro("A terceros");

        // Imprimimos los datos
        System.out.println("PRIMER COCHE");
        c1.imprimeCoche();
        if (c1.matriculaValida()) {
            System.out.println("Matrícula correcta");
        } else {
            System.out.println("Matrícula incorrecta");
        }

        System.out.println("Matrícula: " + c1.getMatricula());
        System.out.println("Año: " + c1.getAno_fabricacion());
        System.out.println("Seguro: " + c1.getAno_fabricacion());

        System.out.println();

        System.out.println("SEGUNDO COCHE");
        c2.imprimeCoche();

        System.out.println("Matrícula: " + c2.getMatricula());
        System.out.println("Año: " + c2.getAno_fabricacion());
        System.out.println("Seguro: " + c2.getSeguro());
    }
}
