public class Estudiante {
    // Atributos
    private String nombre;
    private int edad;

    // Constructor con dos parámetros
    public Estudiante(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // constructor por defecto que llame a un constructor con dos parámetros utilizando this().
    public Estudiante() {
        this("Desconocido", 0); // Llama al constructor con dos parámetros
    }

    // Metodos para imprimir detalles del estudiante
    public void imprimirDetalles() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
    }

    //Metodo principal para probar clase

    public static void main(String[] args) {
        // Crear estudiante usando el constructor con parámetros
        Estudiante estidiante1 = new Estudiante("Ana", 20);
        System.out.println("Estudiante creado con parámetros:");
        estidiante1.imprimirDetalles();

        System.out.println("--------------*********--------------");

        // Crear estudiante usando el constructor por defecto
        Estudiante estudiante2 = new Estudiante();
        System.out.println("Estudiante creado con constructor por defecto:");
        estudiante2.imprimirDetalles();
    }
}
