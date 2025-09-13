public class Estudiante {
    //atributos
    private String nombre;
    private int edad;
    private String curso;

    //constructor por defecto
    public Estudiante() {
        this.nombre = "no asignado";
        this.edad = 0;
        this.curso = "No asignado";
    }

    //constructor con parametros nombre y edad
    public Estudiante(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    
    //constructor con todos los parametros usando this() para llamar al constructor anterior
    public Estudiante(String nombre, int edad, String curso) {
        this(nombre, edad); // Llama al constructor con nombre y edad
        this.curso = curso;
    }

    //metodos get y set
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
    public String getCurso() {
        return curso;
    }
    public void setCurso(String curso) {
        this.curso = curso;
    }

    @Override
    //metodo toString() para mostrar informacion del estudiante
    public String toString() {
        return "Nombre: " + nombre + ", Edad: " + edad + ", Curso: " + curso;
    }
    
}
