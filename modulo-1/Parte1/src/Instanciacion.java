public class Instanciacion {
    public static void main(String[] args) {
        // Instanciación: Clase variable = new Clase();
        // new crea el objeto y la variable guarda una referencia a él.
        Casa casaHector = new Casa();
        // Los atributos no son private, por eso se pueden modificar directamente desde otra clase.
        casaHector.precio = 1000000;
        casaHector.jardin = true;
        casaHector.recamaras =4;
        casaHector.direccion="Av Universidad 100 del valle";
        casaHector.color="Rojo";
        casaHector.imprimir();
        // Casa no sobrescribe toString(): se imprime NombreDeClase@código hash.
        System.out.println("Iniciando la casa hector" + casaHector);
        System.out.println("\tColor: "+casaHector.color);
        System.out.println("\tPrecio: $" + casaHector.precio);
        System.out.println("\tTiene jardin: " + casaHector.jardin);
        System.out.println("\tPrecio de venta: "+casaHector.precioDeVenta());

        // Objeto con los valores iniciales del constructor sin parámetros.
        Casa casaElena = new Casa();
        System.out.println("Iniciando la casa Elena" + casaElena);
        casaElena.imprimir();
        System.out.println("\tDomicilio: " + casaElena.direccion);
        System.out.println("\tRecamaras: " + casaElena.recamaras);
        System.out.println("\tTiene jardin: " + casaElena.jardin);

        // Asignar una referencia no copia el objeto: ambas variables apuntan a la misma casa.
        Casa casaOscar = new Casa();
        casaOscar = casaHector;
        casaOscar.color = "Verde";
        casaOscar.imprimir();
        System.out.println("Iniciando la casa Oscar" + casaOscar);
        System.out.println("\tColor: "+casaOscar.color);
        System.out.println("\tPrecio: $" + casaOscar.precio);
        System.out.println("\tTiene jardin: " + casaOscar.jardin);
        // casaHector también cambió porque es el mismo objeto (mismo código hash).
        System.out.println("\tColor de casaHector: " + casaHector.color);
        System.out.println(casaOscar);

        // Constructor sobrecargado que recibe un char.
        Casa casaMarco = new Casa('A');
        casaMarco.imprimir();
        System.out.println("Iniciando la casa Marco" + casaMarco);
        System.out.println("\tColor: "+casaMarco.color);
        System.out.println("\tDomicilio: "+casaMarco.direccion);
        System.out.println("\tPrecio: $" + casaMarco.precio);
        System.out.println("\tTiene jardin: " + casaMarco.jardin);
        System.out.println("\tPrecio de venta: "+casaMarco.precioDeVenta());

        Casa casaTipoB = new Casa('B');
        casaTipoB.imprimir();
        System.out.println("Iniciando la casa tipoB" + casaTipoB);
        System.out.println("\tColor: "+casaTipoB.color);
        System.out.println("\tPrecio: $" + casaTipoB.precio);
        System.out.println("\tTiene jardin: " + casaTipoB.jardin);
        System.out.println(casaTipoB);

        // No existe case 'C': la casa conserva los valores asignados por this().
        Casa casaTipoC = new Casa('C');
        casaTipoC.imprimir();
        System.out.println("Iniciando la casa tipoC" + casaTipoC);
        System.out.println("\tColor: "+casaTipoC.color);
        System.out.println("\tPrecio: $" + casaTipoC.precio);
        System.out.println("\tTiene jardin: " + casaTipoC.jardin);
        System.out.println("\t Banos: "+casaTipoC.banos);
        System.out.println(casaTipoC);

        // Arreglo de referencias: las posiciones no asignadas quedan en null.
        Casa[] calle = new Casa[10];
        calle[0] = casaHector;
        calle[1] = new Casa('A');
        calle[2] = new Casa('B');
        calle[3] = new Casa('C');
        calle[4] = new Casa(8732); // El int se promueve a double: usa Casa(double)
        calle[5] = casaHector;
        calle[6] = casaOscar;
        for (int i = 0; i < calle.length; i++) {
            System.out.println("Casa "+i);
            // Llamar un método sobre null lanzaría NullPointerException.
            if (calle[i] != null) {
                calle[i].imprimir();
            } else {
                System.out.println("Lote vacío (null)");
            }
        }
        System.out.println("Superficie de la casa 4: " + calle[4].superficie);

        System.out.println("Ejemplo de instanciacion");
    }
}
