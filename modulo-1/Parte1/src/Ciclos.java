import java.util.Scanner;
public class Ciclos {
    public static void main(String[] args) {
        System.out.println("Ciclos");
        // while: imprime los números del 1 al 10.
        int num = 1;
        while(num <= 10){
            System.out.println("Vuelta: " + num);
            num++;
        }
        Scanner sc = new Scanner(System.in);

        char inicial = '-';
        char miInicial = 'H';

        // Se repite mientras la letra no sea la correcta.
        // Scanner no tiene nextChar(): next() lee una palabra y charAt(0) toma su primer carácter.
        while(inicial != miInicial){
            System.out.println("Con que letra crees que comienza mi nombre");
            inicial = sc.next().charAt(0);
        }
        System.out.println("¡Respuesta correcta!");

        /*
        Despliega la tabla de multiplicar de un numero que sera proporcionado por el usuario.
         */
        int contador = 1;

        System.out.println("Ingrese el número para el cual quiere la tabla:");
        int numeroIngresado = sc.nextInt();
        while (contador <= 10) {
            int resultado = numeroIngresado * contador;

            System.out.println(numeroIngresado + " x " + contador + " = " + resultado);

            contador++;
        }
        // do-while: el bloque se ejecuta al menos una vez antes de evaluar la condición.
        int numero = 1;

        do {
            System.out.println(numero);
            numero++;
        } while (numero <= 10);

        sc.close();
    }

}
