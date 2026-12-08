// Enumeración simple: conjunto fijo de constantes con nombre.
enum Tamano {CHICO, MEDIANO, GRANDE}
public class Enumeraciones {
    public static void main(String[] args) {
        System.out.println("Inicializando enumeraciones...");

        Tamano t1 = Tamano.MEDIANO;
        System.out.println("T1 " + t1);
        // La variable puede cambiar a otra constante del mismo enum.
        t1 = Tamano.GRANDE;
        System.out.println("T1 " + t1 + ", posición: " + t1.ordinal());
        // Tamano t2 = Tamano.EXTRA; no compila: la constante no existe en el enum.

        // Uso del enum en un switch.
        String descripcion = switch (t1) {
            case CHICO -> "Para llevar";
            case MEDIANO -> "Estándar";
            case GRANDE -> "Para compartir";
        };
        System.out.println("Descripción: " + descripcion);

        Nivel n1 = Nivel.PLATA;
        System.out.println("N1 " + n1 + " $ " + n1.getPrecio());
        // Las constantes no se pueden modificar: Nivel no tiene setters y sus atributos son final.

        // values() regresa un arreglo con todas las constantes del enum.
        System.out.println("\nNiveles disponibles:");
        for (Nivel nivel : Nivel.values()) {
            System.out.println(nivel.name() + " -> $" + nivel.getPrecio()
                    + ", viajes gratis: " + nivel.getViajesGratisAlMes()
                    + ", descuento: " + (nivel.getDescuento() * 100) + "%");
        }

        // valueOf() obtiene la constante a partir de su nombre.
        Nivel n2 = Nivel.valueOf("ORO");
        // Las constantes se comparan con == porque cada una es un objeto único.
        if (n2 == Nivel.ORO) {
            System.out.println("\nN2 es el nivel más alto: " + n2);
        }
    }
}
