public class Variables {
    public static void main(String[] args) {
        // Definición de variables y tipos de datos.
        // boolean: solo acepta true o false.
        boolean asistio;
        asistio = true;
        boolean aprobo = false;
        System.out.println("¿Asistió? " + asistio + ", ¿aprobó? " + aprobo);

        // Enteros: byte, short, int y long.
        byte edad = 99; // 8 bits: -128 a 127
        short temperatura = 200; // 16 bits: -32,768 a 32,767
        int numbero = 50000; // 32 bits: tipo entero por defecto
        long numeroGrande = 500_000L; // 64 bits: la L indica un literal long
        // Un teléfono es un identificador, no una cantidad: se guarda como String.
        String telefono = "55 1278 3255";
        System.out.println("Edad: " + edad + ", temperatura: " + temperatura);
        System.out.println("Número: " + numbero + ", número grande: " + numeroGrande);
        System.out.println("Teléfono: " + telefono);

        // Reales: cualquier literal con decimales es double; float requiere la F.
        float temperatura2 = 55.5f;
        double temperatura3 = 55.5;
        System.out.println("float: " + temperatura2 + ", double: " + temperatura3);

        // char: un carácter entre comillas simples (2 bytes, UTF-16).
        char inicial = 'a';
        // 'a' vale 97; al sumarle 1 se promueve a int e imprime 98.
        System.out.println(inicial+1);

        // Un char también acepta su código Unicode: 12353 corresponde a 'ぁ'.
        inicial = 12353;
        System.out.println(inicial);

        // String no es un tipo primitivo: es una clase.
        String escuela = "UNAM"; // Entre comillas dobles
        System.out.println(escuela);

        // var infiere el tipo a partir del valor inicial.
        var universidad = "U.N.A.M"; // String
        var ingreso = 2020; // int
        var calificacion = 9.56; // double
        System.out.println(universidad);
        System.out.println(ingreso);
        System.out.println(calificacion);
        var foo = new String(); // String vacío
        foo = "prueba";
        System.out.println(foo);

        // Expresiones: el tipo del resultado depende de los operandos.
        System.out.println(10);
        System.out.println(10.0);
        System.out.println("10");
        System.out.println(16-6);
        System.out.println(16-6.0); // Promoción: el int se convierte a double y el resultado es 10.0
        float castAChar = 78.89F;
        // Casting explícito: 78.89 se trunca a 78, que corresponde a 'N'.
        System.out.println((char)castAChar);
        System.out.println((int)(castAChar + 100)); // Suma en float y después casting a int: 178
        // Una asignación también produce un valor, por eso puede imprimirse.
        System.out.println(castAChar = 123.45F);
    }
}
