import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

// Cada expresión lambda implementa el único método abstracto de una interfaz funcional de java.util.function.
public class ExpresionesLamda {
    public static void main(String[] args) {
        System.out.println("***ExpresionesLamda***");
        System.out.println("** Predicate **");
        // Predicate<T>: recibe un valor y regresa un boolean con su método test(T entrada).
        Predicate<Integer> esMayorDeEdad = edad -> edad >= 18;
        // Lambda con bloque de instrucciones: requiere llaves y return.
        Predicate<Double> aprobado =  (calificacion) ->{
            boolean resultado = (calificacion >= 6 && calificacion <= 10);
            return resultado;
        };

        Predicate<Integer> esPar = (numero) -> (numero % 2 == 0);
        Predicate<Cliente> clienteValido = cliente -> cliente.getEdad() >= 18;

        boolean valorTest = esMayorDeEdad.test(18);
        Cliente c1 = new Cliente();
        System.out.println(valorTest);
        System.out.println(aprobado.test(6.7));
        System.out.println(aprobado.test(3.2));
        System.out.println(esPar.test(7));
        System.out.println(esPar.test(8));
        c1.setEdad(29);
        System.out.println(clienteValido.test(c1));

        System.out.println("\n** Function **");
        // Function<T, R>: recibe un valor de tipo T y regresa uno de tipo R con apply().
        // Se usa Number porque es la clase padre de Integer y Double, así acepta ambos.
        Function<Number, String> numeroATexto = n -> "Numero "+n;
        Function<String, String> limpia = s -> s.trim().toUpperCase().replace("<", "-");

        System.out.println(numeroATexto.apply(10.8));
        System.out.println(numeroATexto.apply(7));
        System.out.println(limpia.apply(" unam <"));
        System.out.println(limpia.apply(" UnaM "));
        System.out.println(limpia.apply("<font>  unam <"));

        System.out.println("\n** Consumer **");
        // Consumer<T>: recibe un valor y no regresa nada; se ejecuta con accept().
        Consumer<String> imprime = valor -> System.out.println(valor);
        imprime.accept("hola mundo");
        imprime.accept(limpia.apply("hola mundo"));

        System.out.println("\n** Supplier **");
        // Supplier<T>: no recibe parámetros y regresa un valor del tipo indicado con get().
        Supplier<Double> numeroAleatorio = () -> Math.random()*100;
        System.out.println(numeroAleatorio.get());

        System.out.println("\n** BiFunction **");
        // BiFunction<T, U, R>: recibe dos valores y regresa un resultado con apply().
        BiFunction<Double, Integer, Double> aplicarDescuento = (precio, porcentaje) -> precio - (precio * porcentaje / 100);
        System.out.println("Precio con 10% de descuento: " + aplicarDescuento.apply(250.0, 10));

        System.out.println("\n** BiPredicate **");
        // BiPredicate<T, U>: recibe dos valores y regresa un boolean con test().
        BiPredicate<String, Integer> longitudValida = (texto, minimo) -> texto.length() >= minimo;
        System.out.println(longitudValida.test("12345", 8));
        System.out.println(longitudValida.test("contrasena2026", 8));
    }
}
