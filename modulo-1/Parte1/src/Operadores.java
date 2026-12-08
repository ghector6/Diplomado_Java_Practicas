public class Operadores {
    public static void main(String[] args) {
        System.out.println("Operadores aritmeticos");
        // El casting se aplica a 1 antes de dividir: 0.3333333333333333
        System.out.println((double)1/3);
        // Primero se evalúa el paréntesis: 1 / 3 es división entera (0) y después se convierte a 0.0.
        System.out.println((double)(1/3));

        int numero = 5;
        numero += 10; // 15
        numero++;     // 16
        // Postincremento: imprime 16 y después numero cambia a 17.
        System.out.println(numero++);
        // Preincremento: primero cambia a 18 y después imprime 18.
        System.out.println(++numero);
    }
}
