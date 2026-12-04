public class Asignatura {
    // Atributos
    private String nombre;
    private int codigo;
    private int curso;

    // constructor
    public Asignatura(String nombre, int codigo, int curso){
        this.nombre= nombre;
        this.codigo = codigo;
        this.curso = curso;

    }


    // getters
    public String getNombre(){
        return nombre;
    }

    public int getCodigo() {
        return codigo;
    }
    private  int getCurso(){
        return curso;
    }

    @Override

    //toString
    public String toString(){
        String mensaje="nombre:"+nombre+"\ncodigo:"+codigo+"\ncurso:"+curso;
        return mensaje;
    }

}
