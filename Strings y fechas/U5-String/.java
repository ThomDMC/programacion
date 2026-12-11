public class CuentaBancaria {
    private String nombreTitular;
    private int numeroCuenta;
    private double saldoDisponible;
    private int operaciones; // Quitamos 'static' para que sea por cuenta
    private String email;

    // Constructor
    public CuentaBancaria(String nombreTitular, int numeroCuenta) {
        this.nombreTitular = nombreTitular;
        this.numeroCuenta = numeroCuenta;
        this.saldoDisponible = 0;
        this.operaciones = 0;
        this.email = "No asignado";
    }

    // Getters
    public String getNombreTitular() {
        return nombreTitular;
    }

    public int getNumeroCuenta() {
        return numeroCuenta; // Faltaba ';'
    }

    public double getSaldoDisponible() {
        return saldoDisponible;
    }

    public int getOperaciones() {
        return operaciones;
    }

    public String getEmail() { // Cambiado de 'int' a 'String'
        return email;
    }

    // Método para ingresar dinero
    public void ingresar(double cantidad) {
        if (cantidad > 0) {
            saldoDisponible += cantidad;
            operaciones++;
        }
    }

    // Método para retirar dinero
    public void retirar(double cantidad) {
        if (cantidad > 0 && saldoDisponible >= cantidad) {
            saldoDisponible -= cantidad;
            operaciones++; // Añadido contador de operaciones
        } else {
            System.out.println("Operación rechazada.\nSaldo insuficiente."); // Faltaba ';'
        }
    }

    // Método que muestra todos los datos
    @Override
    public String toString() {
        return "Los datos de la cuenta son:\n"
                + "Nombre: " + nombreTitular + "\n"
                + "Número de cuenta: " + numeroCuenta + "\n"
                + "Saldo disponible: " + saldoDisponible + "\n"
                + "Número de operaciones: " + operaciones + "\n"
                + "Email: " + email;
    }

    public boolean esMayorSaldo(CuentaBancaria otraCuenta) {
        return this.saldoDisponible > otraCuenta.getSaldoDisponible(); // Sin paréntesis en el atributo o usando getter
    }

    // AMPLIACIÓN: Añadir y validar email
    public boolean actualizaEmail(String email) {
        if (esEmailValido(email)) {
            this.email = email.trim();
            return true;
        } else {
            return false;
        }
    }

    // Cambiado de 'void' a 'boolean'
    public boolean esEmailValido(String email) {
        if (email == null) {
            return false;
        }

        // Quitamos espacios del principio y del final
        email = email.trim();

        // Longitud total
        if (email.length() == 0 || email.length() > 320) {
            return false;
        }

        // Sin espacios intermedios
        if (email.contains(" ")) {
            return false;
        }

        // Exactamente una @
        int arroba = email.indexOf('@');
        if (arroba == -1 || arroba != email.lastIndexOf('@')) {
            return false;
        }

        String local = email.substring(0, arroba);
        String dominio = email.substring(arroba + 1);

        // Longitudes de cada parte
        if (local.length() == 0 || local.length() > 64) {
            return false;
        }
        if (dominio.length() == 0 || dominio.length() > 255) {
            return false;
        }

        // Puntos bien colocados en las dos partes
        if (!puntosCorrectos(local) || !puntosCorrectos(dominio)) {
            return false;
        }

        // Tiene que haber un punto entre dominio y extensión
        if (!dominio.contains(".")) {
            return false;
        }
        // Caracteres permitidos en la parte local según RFC
            String charsLocal = "a-zA-Z0-9!#$%&'*+/=?\\^_`{|}~-";
        
            
            // Parte local: caracteres permitidos, sin empezar/terminar en punto ni tener dos seguidos
            // Parte dominio: letras, números, guiones y al menos un punto con extensión
            String regex = "^[" + charsLocal + "]+(?:\\.[" + charsLocal + "]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,}$";
        
            return email.matches(regex);

        return true; // Faltaba devolver true si pasa todas las validaciones
    }

    // Método auxiliar sacado fuera de esEmailValido()
    private boolean puntosCorrectos(String texto) {
        return !texto.startsWith(".") && !texto.endsWith(".") && !texto.contains("..");
    }
}
