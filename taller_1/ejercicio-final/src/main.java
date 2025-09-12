public class main {
    //metodo main
    public static void main(String[] args) {
        //crear objeto de la clase Estudiante usando el constructor por defecto
        Estudiante estudiante1 = new Estudiante();
        System.out.println("Estudiante 1:");
        System.out.println("Nombre: " + estudiante1.getNombre());
        System.out.println("Edad: " + estudiante1.getEdad());
        System.out.println("Curso: " + estudiante1.getCurso());
        System.out.println();

        //crear objeto de la clase Estudiante usando el constructor con dos parametros
        Estudiante estudiante2 = new Estudiante("Juan", 20);
        System.out.println("Estudiante 2:");
        System.out.println("Nombre: " + estudiante2.getNombre());
        System.out.println("Edad: " + estudiante2.getEdad());
        System.out.println("Curso: " + estudiante2.getCurso());
        System.out.println();

        //crear objeto de la clase Estudiante usando el constructor con tres parametros
        Estudiante estudiante3 = new Estudiante("Maria", 22, "Matematicas");
        System.out.println("Estudiante 3:");
        System.out.println("Nombre: " + estudiante3.getNombre());
        System.out.println("Edad: " + estudiante3.getEdad());
        System.out.println("Curso: " + estudiante3.getCurso());
        System.out.println();

        //crear objeto de la clase CuentaBancaria usando el constructor por defecto
        CuentaBancaria cuenta1 = new CuentaBancaria();
        System.out.println("Cuenta Bancaria 1:");
        System.out.println("Numero de Cuenta: " + cuenta1.getNumeroCuenta());
        System.out.println("Saldo: " + cuenta1.getSaldo());
        System.out.println("Tipo de Cuenta: " + cuenta1.getTipoCuenta());
        System.out.println();

        //crear objeto de la clase CuentaBancaria usando el constructor con dos parametros
        CuentaBancaria cuenta2 = new CuentaBancaria("1234567890", "Corriente");
        System.out.println("Cuenta Bancaria 2:");
        System.out.println("Numero de Cuenta: " + cuenta2.getNumeroCuenta());
        System.out.println("Saldo: " + cuenta2.getSaldo());
        System.out.println("Tipo de Cuenta: " + cuenta2.getTipoCuenta());
        System.out.println();

        //crear objeto de la clase CuentaBancaria usando el constructor con tres parametros
        CuentaBancaria cuenta3 = new CuentaBancaria("0987654321", 1500.75f, "Ahorros");
        System.out.println("Cuenta Bancaria 3:");  
    } 
}
