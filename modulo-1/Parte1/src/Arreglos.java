import java.util.Arrays;

public class Arreglos {

    public static void main(String[] args) {

        System.out.println("Arreglos");

        // =========================
        // DECLARACION DE ARREGLOS
        // =========================

        // Un arreglo agrupa elementos del mismo tipo y tiene tamaño fijo.
        // Forma recomendada: tipo[] nombre;
        int[] numeros;
        double[] precios;
        String[] nombres;

        // Tambien puede almacenar referencias a objetos.
        // Ejemplo futuro: Cliente[] clientes;

        // Los arreglos en Java son objetos.

        // Declara una variable de referencia y crea un arreglo de 5 enteros.
        // El objeto arreglo se crea en el heap.
        int[] asistencias = new int[5];

        // Los double se inicializan automaticamente en 0.0.
        double[] calificaciones = new double[5];

        // Los tipos de referencia se inicializan automaticamente en null.
        String[] cursos = new String[5];

        int i;


        // =========================
        // ACCESO POR INDICE
        // =========================

        // Los indices comienzan en 0.
        asistencias[1] = 100; // Segunda posicion.
        asistencias[4] = 400; // Quinta y ultima posicion.

        // length contiene la cantidad de elementos del arreglo.
        // Se usa < porque el ultimo indice es length - 1.
        for (i = 0; i < asistencias.length; i++) {
            System.out.println(asistencias[i]);
        }

        // Resultado conceptual:
        // Indice:     0    1    2    3    4
        // Contenido: [0] [100] [0] [0] [400]


        // =========================
        // VALORES PREDETERMINADOS
        // =========================

        calificaciones[0] = 8.7;
        calificaciones[1] = 8.5;
        calificaciones[3] = 10;

        // Las posiciones no asignadas conservan 0.0.
        for (i = 0; i < calificaciones.length; i++) {
            System.out.println(calificaciones[i]);
        }

        // Resultado:
        // [8.7, 8.5, 0.0, 10.0, 0.0]


        // =========================
        // ARREGLOS DE REFERENCIAS
        // =========================

        cursos[0] = "Java OOP";

        // cursos[1] no se asigna, por lo tanto conserva null.

        cursos[2] = "Persistencia";

        for (i = 0; i < 3; i++) {
            System.out.println(cursos[i]);
        }

        // Arrays.toString() permite ver el contenido del arreglo.
        System.out.println(Arrays.toString(cursos));

        // Resultado:
        // [Java OOP, null, Persistencia, null, null]


        // =========================
        // INICIALIZACION DIRECTA
        // =========================

        // Java determina el tamaño a partir de los elementos.
        int[] edades = {18, 20, 25, 30};

        System.out.println(Arrays.toString(edades));


        // =========================
        // ARREGLO DE ARREGLOS
        // =========================

        // Un arreglo bidimensional es tecnicamente un arreglo
        // cuyos elementos son referencias a otros arreglos.
        //
        // Aqui se crean 19 arreglos internos de 6 double cada uno.
        double[][] calificacionesFinales = new double[19][6];

        // Primer indice  -> selecciona el arreglo interno (fila).
        // Segundo indice -> selecciona un elemento de ese arreglo (columna).
        calificacionesFinales[0][0] = 8.5;
        calificacionesFinales[0][1] = 9.0;
        calificacionesFinales[0][2] = 10.0;

        calificacionesFinales[1][0] = 7.5;
        calificacionesFinales[1][1] = 8.0;
        calificacionesFinales[1][2] = 9.5;

        // Conceptualmente:
        //
        // calificacionesFinales
        //        |
        //        +--> [8.5][9.0][10.0][0.0][0.0][0.0]
        //        +--> [7.5][8.0][ 9.5][0.0][0.0][0.0]
        //        +--> [0.0][0.0][ 0.0][0.0][0.0][0.0]
        //        ...
        //
        // Cada fila es un arreglo independiente.

        // length del arreglo principal = numero de filas.
        System.out.println("Filas: " + calificacionesFinales.length);

        // length de un arreglo interno = numero de columnas de esa fila.
        System.out.println("Columnas: " + calificacionesFinales[0].length);


        // =========================
        // RECORRER ARREGLO DE ARREGLOS
        // =========================

        // El primer ciclo recorre las filas.
        for (int fila = 0; fila < calificacionesFinales.length; fila++) {

            // El segundo ciclo recorre los elementos de cada fila.
            for (int columna = 0;
                 columna < calificacionesFinales[fila].length;
                 columna++) {

                System.out.print(
                        calificacionesFinales[fila][columna] + " "
                );
            }

            System.out.println();
        }

        // Tambien podemos imprimir una fila completa.
        System.out.println(Arrays.toString(calificacionesFinales[0]));


        // =========================
        // ARREGLO IRREGULAR
        // =========================

        // Podemos crear solamente el arreglo exterior.
        double[][] grupos = new double[3][];

        // Cada arreglo interno puede tener un tamaño diferente.
        grupos[0] = new double[2];
        grupos[1] = new double[4];
        grupos[2] = new double[1];

        // Conceptualmente:
        //
        // grupos
        //   |
        //   +--> [0.0][0.0]
        //   +--> [0.0][0.0][0.0][0.0]
        //   +--> [0.0]
        //
        // Esto se conoce como arreglo irregular o jagged array.

        grupos[0][0] = 8.5;
        grupos[1][3] = 10.0;
        grupos[2][0] = 9.0;

        // Cada fila usa su propio length.
        for (int fila = 0; fila < grupos.length; fila++) {

            for (int columna = 0;
                 columna < grupos[fila].length;
                 columna++) {

                System.out.print(grupos[fila][columna] + " ");
            }

            System.out.println();
        }
    }
}