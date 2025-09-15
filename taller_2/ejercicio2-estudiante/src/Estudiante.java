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
}
