/*Ejercicio 1: Crear una clase Libro
Crea una clase Libro con las siguientes propiedades: titulo, autor, numeroPaginas. Define:
1.	Un constructor por defecto que asigne valores predeterminados.
2.	Un constructor parametrizado que permita asignar valores específicos.
3.	Métodos para mostrar los detalles del libro.
 */

public class Libro {
    private String titulo;
    private String autor;
    private int numeroPaginas;

    //constructor por defecto
    public Libro() {
        this.titulo = "Desconocido";
        this.autor = "Desconocido";
        this.numeroPaginas = 0;
    }

    //constructor con parametros
    public Libro(String titulo, String autor, int numeroPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
    }

    //metodo mostrarInfo
    public void mostrarDetalles() {
        System.out.println("Título: " + titulo +
                           ", Autor: " + autor +
                           ", Páginas: " + numeroPaginas);
    }

    //calse principal para probar la clase
    public static void main(String[] args) {
        //crear objeto con constructor por defecto
        Libro libro1 = new Libro();
        libro1.mostrarDetalles();

        //crear objeto con constructor con parametros
        Libro libro2 = new Libro("Cien Años de Soledad", "Gabriel García Márquez", 417);
        libro2.mostrarDetalles();
    }
}