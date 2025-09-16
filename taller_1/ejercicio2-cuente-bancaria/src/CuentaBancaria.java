public class CuentaBancaria {
    // Atributos
    private String numeroCuenta;
    private double saldo;
    private String tipoCuenta;

    // Constructor por defecto
    public CuentaBancaria() {
        this.numeroCuenta = "0000000000";
        this.saldo = 0.0;
        this.tipoCuenta = "No tipo";
    }

    // Constructor con dos parámetros
    public CuentaBancaria(String numeroCuenta, String tipoCuenta) {
        this.numeroCuenta = numeroCuenta;
        this.tipoCuenta = tipoCuenta;
    }

    //comstructor sobrecargado con tres parametros
    public CuentaBancaria(String numeroCuenta, double saldo, String tipoCuenta) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.tipoCuenta = tipoCuenta;
    }
    // Metodo mostrar detalles de la cuenta
        public void mostrarDetalles() {
        System.out.println("\nCuenta: " + numeroCuenta + "\nTipo: " + tipoCuenta + "\nSaldo: $" + saldo);
    }

    //clase principal para prueba de clase
    public static void main(String[] args) {
        //Creacion de objeto sin parametros
        CuentaBancaria cuenta1 = new CuentaBancaria();
        System.out.println("\nCuenta 1");

        cuenta1.mostrarDetalles();

        //creacion de objetos con dos parametros

        CuentaBancaria cuenta2 = new CuentaBancaria("NC012345678", "Ahorros");
        System.out.println("\nCuenta 2");
        cuenta2.mostrarDetalles();


        //creacion de onjeto con tres parametros, contructor sobrecargado
        CuentaBancaria cuenta3 = new CuentaBancaria("NC6541230",2536.5, "Credito");
        System.out.println("\nCuenta 3");
        cuenta3.mostrarDetalles();
        
    }

}


