import java.util.InputMismatchException;
import java.util.Scanner;

public class Excepciones {
    // throws documenta que el método puede lanzar MiExcepcion.
    // Al ser una excepción no comprobada, declararla no es obligatorio.
    public static void metodo (int numero) throws MiExcepcion {
        if(numero == 4){
            MiExcepcion newExcepcion = new MiExcepcion("Se ha producido un error con el número 4");
            // throw lanza la excepción; crearla con new no es suficiente.
            throw newExcepcion;
        }
        System.out.println("numero recibido: " + numero);
    }

    public static void main(String[] args) {
        System.out.println("Manejo de excepciones ");
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame un numero entero: ");
        int numero = 0;
        double[] numeros = {3,6,5,7,500,988,234,3,543};
        try {
            numero = sc.nextInt();
            System.out.println("1000 / " + numero + " = " + (1000/numero));
            System.out.println("Elemento en la posición " + numero + ": " + numeros[numero]);
            if(numero == 6){
                ArithmeticException newException = new ArithmeticException("Se lanzó manualmente una ArithmeticException");
                throw newException;
            }
            if(numero == 5){
                MiExcepcion newException = new MiExcepcion("Se lanzó MiExcepcion con el número 5");
                throw newException;
            }

            // Si metodo() lanza la excepción, se propaga hasta este try.
            metodo(numero);
            System.out.println("Ultima linea del try ");
        // Los catch se revisan en orden; cada uno atrapa un tipo de excepción específico.
        }catch (InputMismatchException e){
            System.out.println("Solo se aceptan números enteros.");
        }catch (ArithmeticException e){
            System.out.println(e.getMessage());
            System.out.println("Operación aritmética no válida.");
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("La posición no existe en el arreglo de " + numeros.length + " elementos.");
        // Captura la excepción personalizada.
        }catch (MiExcepcion e){
            System.out.println("Excepción personalizada: " + e.getMessage());
        }
        // finally se ejecuta siempre, ocurra o no una excepción; se usa para liberar recursos.
        finally {
            System.out.println("Bloque finally: se cierra el Scanner.");
            sc.close();
        }

        Cliente cliente = new Cliente();
        System.out.println(cliente);
        cliente.setEdad(30);
        System.out.println(cliente);

        // setEdad() lanza IllegalArgumentException si la edad es menor de 18.
        try{
            cliente.setEdad(11);
            System.out.println(cliente);
        }catch (IllegalArgumentException e){
            System.out.println("Edad no válida: " + e.getMessage());
        }
        System.out.println("El programa continúa después de manejar la excepción.");
    }
}
