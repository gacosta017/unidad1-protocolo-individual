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

    //metodos get y set
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }   

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    //metodo mostrarInfo
    public void mostrarDetalles() {
        System.out.println("Título: " + titulo +
                           ", Autor: " + autor +
                           ", Páginas: " + numeroPaginas);
    }
}