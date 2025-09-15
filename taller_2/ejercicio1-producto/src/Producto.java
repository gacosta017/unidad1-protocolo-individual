public class Producto {
    // Atributos
    private String nombre;
    private double precio;

    // Constructor con parámetros
    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }
    // Metodo mostrarProducto
    public void mostrarProducto() {
        System.out.println("Nombre: " + nombre + ", Precio: $" + precio);
    }
}
