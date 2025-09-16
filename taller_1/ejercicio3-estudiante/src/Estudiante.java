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

    //metodo para mostrar informacion del estudiante
    public void mostrarDetalles (){
        System.out.println("Nombre: " + nombre + ", Edad: " + edad + ", Curso: " + curso);
    }
    
    //Metodo principal para probar clase
    public static void main(String[] args) {

        //Objeto creado por constructor por defecto, sin parametros
        Estudiante estudiante1 = new Estudiante();

        //Creacion de objeto Constructor con dos parametros
        Estudiante estudiante2 = new Estudiante("Ana", 20);

        //Creacion de objeto con constructor con todos los parametros usando this() para llamar al constructor anterior
        Estudiante Estudiante3 = new Estudiante("Luis", 22, "Programación Orientada a Objetos");

        estudiante1.mostrarDetalles();
        estudiante2.mostrarDetalles();
        Estudiante3.mostrarDetalles();
    }

}
