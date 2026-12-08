public class Recursividad {

    // Método recursivo: se llama a sí mismo con un problema más pequeño.
    // Regresa long porque el factorial de un entero siempre es entero.
    public static long factorial(int n){
        if (n < 0) {
            throw new IllegalArgumentException("El factorial no está definido para números negativos");
        }
        // Caso base: detiene la recursividad.
        if (n == 0 || n == 1) {
            return 1;
        }
        // Caso recursivo.
        return n * factorial(n - 1);
    }


    public static void main(String[] args) {
        System.out.println("Recursividad");
        System.out.println("5! = " + factorial(5));
    }
}
