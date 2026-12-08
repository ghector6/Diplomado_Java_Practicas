import java.util.ArrayList;
import java.util.Arrays;

public class LamdaConColecciones {
    public static void main(String[] args) {
        System.out.println("Uso lambdas con colecciones");

        ArrayList<Integer>  numeros = new ArrayList<>(Arrays.asList(0,1,1,2,3,5,8,13,21,34,55,89));
        System.out.println();

        //Explicar el flujo siguiente.
        numeros.stream()
                .filter(numero -> numero % 2 == 0)
                .forEach(x -> System.out.println(x));


    }
}
