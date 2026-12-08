package dia01;

public class PruebaLibros {
    public static void main(String[] args) {
        Libro libroDefault = new Libro();
        System.out.println("Libro default = " + libroDefault);
        Libro libroSoloTitulo = new Libro("Inside the Machine");
        System.out.println("Libro soloTitulo = " + libroSoloTitulo);
        Libro libroTresAtributos = new Libro("Modern Operating Systems", "Anrew Tannenbaum", 600);
        System.out.println("Libro TresAtributos = " + libroTresAtributos);
        System.out.println(Libro.getTotalLibros());

    }
}
