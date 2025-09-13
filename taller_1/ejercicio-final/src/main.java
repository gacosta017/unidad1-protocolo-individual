//importacion de clase para entrada de datos
import java.util.Scanner;


public class Main {
    //metodo main
    public static void main(String[] args) {

        //crear objeto Scanner para entrada de datos
        Scanner sc = new Scanner(System.in);

        //crear objeto Libro 
        Libro libro1 = new Libro(); // constructor por defecto
        Libro libro2 = new Libro("1984", "George Orwell", 328); // constructor con parametros
    
        //pedir datos del libro1 al usuario
        System.out.println("Ingrese el titulo del libro:"); 
        libro1.setTitulo(sc.nextLine());
        System.out.println("Ingrese el autor del libro:"); 
        libro1.setAutor(sc.nextLine());
        System.out.println("Ingrese el numero de paginas del libro:");
        libro1.setNumeroPaginas(sc.nextInt());
        sc.close();

        //mostrar informacion de los libros usando toString()
        System.out.println("Detalles del libro 1:");
        System.out.println(libro1.toString());
        System.out.println("Detalles del libro 2:");
        System.out.println(libro2.toString());

        //crear objeto CuentaBancaria
        CuentaBancaria cuenta1 = new CuentaBancaria(); // constructor por defecto
        CuentaBancaria cuenta2 = new CuentaBancaria("NC123456", "Ahorros"); // constructor con dos parametros
        CuentaBancaria cuenta3 = new CuentaBancaria("NC654321", 1500.85f, "Corriente"); // constructor sobrecargado, tres parametros
        
        //ingresar saldo cuenta2 por consola 
        System.out.println("Ingrese el saldo inicial para la cuenta 2:");
        cuenta2.setSaldo(sc.nextFloat());
        sc.nextLine(); 

        //ingresar datos de cuenta1
        System.out.println("Ingrese el numero de cuenta:");
        cuenta1.setNumeroCuenta(sc.nextLine());
        System.out.println("Ingrese el nombre del titular:");
        cuenta1.setNombreTitular(sc.nextLine());
        System.out.println("Ingrese el saldo inicial:");
        cuenta1.setSaldo(sc.nextDouble());
        sc.close();

        //mostrar informacion de las cuentas bancarias usando toString()
        System.out.println("Detalles de la cuenta 1:"); 
        System.out.println(cuenta1.toString());
        System.out.println("Detalles de la cuenta 2:"); 
        System.out.println(cuenta2.toString());
        System.out.println("Detalles de la cuenta 3:"); 
        System.out.println(cuenta3.toString());

        //crear objeto Estudiante
        Estudiante estudiante1 = new Estudiante("Alicia", 25); // constructor con parametro
        Estudiante estudiante2 = new Estudiante("Gerson", 38, "POO"); // constructor con todos los parametros usando this()

        //mostrar informacion de los estudiantes usando metodos get
        System.out.println("Detalles del estudiante 1:");
        System.out.println("Nombre: " + estudiante1.getNombre() + ", Edad: " + estudiante1.getEdad() + ", Curso: " + estudiante1.getCurso());

        //mostrar informacion del estudiante2 usando toString()
        System.out.println("Detalles del estudiante 2:");
    } 
}
