public class UsoIncorrectoThis {
    //atributo para ejercicio
    private String atributoTexto;

    //constructor
    public UsoIncorrectoThis() {
        this.atributoTexto = "Ejemplo de uso de 'this'";
    }

    //Uso de this en un Contexto Estático
    public static void verAtributoIncorrecto() {
        //System.out.println(this.atributoTexto); // Error: No se puede usar 'this' en un contexto estático
    }   
    //metodod e instancia, no estatico, permite usar 'this'
    public void verAtributoCorrecto() {
        System.out.println(this.atributoTexto); // Correcto: 'this' se refiere a la instancia actual
    }
    public static void mostrarAviso() {
        System.out.println("No se puede usar 'this' en un método estático.");
    }

}


