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

    public class Main {
        public static void main(String[] args) {
            // Crear instancia de Producto
            Producto producto = new Producto("Laptop", 999.99);
            // Mostrar detalles del producto
            producto.mostrarProducto();
        }
    }
}
