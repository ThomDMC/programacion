public class Ejercicio2 {

    // 1. Devuelve la mitad inicial de la cadena
    public static String mitadInicial(String cadena) {
        return cadena.substring(0, cadena.length() / 2);
    }

    // 2. Sustituye todas las ocurrencias de "es" por "no es"
    public static String sustituirEs(String cadena) {
        return cadena.replace("es", "no es");
    }

    // 3. Cuenta cuántas veces aparece una cadena dentro de un texto
    public static int contarOcurrencias(String texto, String buscada) {
        if (buscada.isEmpty()) {
            return 0;
        }
        int contador = 0;
        int pos = texto.indexOf(buscada);
        while (pos != -1) {
            contador++;
            pos = texto.indexOf(buscada, pos + buscada.length());
        }
        return contador;
    }

    // Expresiones regulares 1: vocales minúsculas -> 'a'
    public static String vocalesAA(String cadena) {
        return cadena.replaceAll("[aeiou]", "a");
    }

    // Expresiones regulares 2: grupos de dígitos -> '*'
    public static String digitosAsterisco(String cadena) {
        return cadena.replaceAll("\\d+", "*");
    }
    // Repaso 1: número de palabras
        public static int contarPalabras(String cadena) {
            String limpia = cadena.trim();
            if (limpia.isEmpty()) {
                return 0;
            }
            return limpia.split("\\s+").length;
        }
    
        // Repaso 2: siglas (inicial de cada palabra en mayúsculas)
        public static String siglas(String cadena) {
            String resultado = "";
            String limpia = cadena.trim();
            if (limpia.isEmpty()) {
                return resultado;
            }
            for (String palabra : limpia.split("\\s+")) {
                resultado += Character.toUpperCase(palabra.charAt(0));
            }
            return resultado;
        }
    
        public static void main(String[] args) {
            System.out.println("--- Ejercicio 2.1 ---");
            System.out.println(mitadInicial("Hola que tal"));
            System.out.println(mitadInicial("Adiós"));
    
            System.out.println("--- Ejercicio 2.2 ---");
            System.out.println(sustituirEs("esto1234es5678bueno900"));
    
            System.out.println("--- Ejercicio 2.3 ---");
            String texto = "En un lugar de la mancha, de cuyo nombre no puedo acordarme";
            System.out.println("Veces que aparece 'o': " + contarOcurrencias(texto, "o"));
    
            System.out.println("--- Expresiones regulares 1 ---");
            System.out.println(vocalesAA("esto1234es5678bueno900"));
    
            System.out.println("--- Expresiones regulares 2 ---");
            System.out.println(digitosAsterisco("esto1234es5678bueno900"));
    
            System.out.println("--- Repaso ---");
            System.out.println("Palabras: " + contarPalabras("Producto Bruto Interno"));
            System.out.println("Siglas: " + siglas("Producto Bruto Interno"));
        }
}
