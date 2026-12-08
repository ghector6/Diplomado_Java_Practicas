public class Subrutinas {

    /*
    En programación general, una función es una subrutina que produce un valor.

En Java, las funciones se declaran dentro de clases, por lo que técnicamente se llaman métodos.

En Java tenemos:

- Métodos `void`, que no devuelven un valor.
- Métodos con un tipo de retorno, que sí devuelven un valor.
     */
    // Método void: no recibe parámetros ni devuelve un valor.
    public static void saluda(){
        System.out.println("Hola mundo");
    }

    // Método void con un parámetro.
    public static void bienvenida(String nombre){
        System.out.println("Bienvenido: " + nombre);
    }

    // Método que devuelve un valor con return.
    public static int siempre2026(){
        return 2026;
    }
    //La sobrecarga, u overloading, consiste en declarar varios métodos con el mismo nombre, pero con diferentes listas de parámetros.
    //1. Deben tener el mismo nombre.
    //2. Deben variar en la cantidad de parámetros, sus tipos o su orden.
    //3. Pueden tener tipos de retorno diferentes.
    //4. No pueden diferenciarse solamente por el tipo de retorno.
    public static double suma (int a, int b){
        return a+b;
    }
    public static double suma (double a){
        return a+0;
    }
    public static double suma (double a, double b){
        return a+b;
    }
    public static double suma (double a, double b, double c){
        return a+b+c;
    }
    public static String suma (String a, String b){
        return a+b;
    }
    public static void main(String[] args) {
        System.out.println("Subrutinas");
        saluda();
        bienvenida("Hector");
        int entero = 0;
        byte variableByte = 7;
        long variableLong = 300;

        System.out.println(siempre2026());
        System.out.println(suma(10,20));
        System.out.println(suma(100.0, 200));
        System.out.println(suma("Hola ", "mundo"));
        System.out.println(suma(8));

        // Promoción de argumentos: Java elige la sobrecarga compatible más cercana.
        System.out.println(suma(variableByte, 3)); // byte se promueve a int: suma(int, int)
        System.out.println(suma(variableLong, 2)); // long no cabe en int: suma(double, double)
        System.out.println(suma(entero)); // int se promueve a double: suma(double)
    }
}
