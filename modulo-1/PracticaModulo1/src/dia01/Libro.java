package dia01;

public class Libro {
    private String titulo;
    private String autor;
    private int paginas;
    private boolean disponible;
    private static int totalLibros = 0;

    public Libro(){
        setTitulo("");
        setAutor("");
        setPaginas(0);
        setDisponible(false);
        totalLibros++;
    }
    public Libro(String titulo){
        this();
        setTitulo(titulo);
    }
    public Libro(String titulo, String autor,  int paginas){
        this();
        setTitulo(titulo);
        setAutor(autor);
        setPaginas(paginas);
    }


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

    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        this.paginas = paginas;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    public static int getTotalLibros() {
        return totalLibros;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "titulo='" + getTitulo() + '\'' +
                ", autor='" + getAutor() + '\'' +
                ", paginas=" + getPaginas() +
                ", disponible=" + isDisponible() +
                '}';
    }
}
