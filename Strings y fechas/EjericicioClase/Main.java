public class Main {

    public static void main(String[] args) {
        String cad1 = "En un lugar de la Mancha";
        String cad2 = "de cuyo nombre";
        
        //junta dos string
        System.out.println(cad1.concat(cad2));
        
        // añade un espacio cuando juntas los Strings
        System.out.println(cad1.concat(" ".concat(cad2)));
        
        //cuenta el numero de caracteres
        System.out.println(cad1.length());
        
        // muestra el caracter que est en sa posicion
        System.out.println(cad1.charAt(4));
        
        //muestra los caracteres que estan entre los dos numeros
        System.out.println(cad1.substring(3, 9));

        // muestra el caracter  seleccionado,el priemro
        System.out.println(cad1.indexOf('a'));

        //muestra el primer caracter apartir de la posicion 10
        System.out.println(cad1.indexOf('a', 10));
        
        //muestra la ultima posicion en la que esta a
        System.out.println(cad1.lastIndexOf('a'));
        
        // dice si el String acaba en la cadena de caracteres otrogada y muestra
        // si es true o false
        System.out.println(cad1.endsWith("cha"));
        
        //remplaza el caracter por otro
        System.out.println(cad1.replace('a', 'A').replace('u', 'A'));

        //remplaza una linea de caracteres por otra
        System.out.println(cad1.replace("un", "UN"));

        //pasa a mayusculas
        System.out.println(cad1.toUpperCase());
    }
}
