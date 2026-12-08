import java.util.ArrayList;
import java.util.Collections;

public class EjemploArrayList {
    public static void main(String[] args) {
        System.out.println("Ejemplo ArrayList");

        // Declaración y creación de ArrayList con su tipo genérico.
        ArrayList<String> estudiantes = new ArrayList<String>();
        ArrayList<Double> calificaciones = new ArrayList<Double>();
        ArrayList<Cliente> clientes = new ArrayList<Cliente>();

        // Agregar elementos
        estudiantes.add("JoseLuis");
        estudiantes.add("Luis");
        estudiantes.add("Jesus");
        estudiantes.add("Renata");

        System.out.println("Estudiantes: " + estudiantes);

        calificaciones.add(5.34);
        calificaciones.add(8.12);
        //calificaciones.add(10); // no compila: un int no se convierte automáticamente a Double
        calificaciones.add(9.34);
        calificaciones.add(10.0);

        System.out.println("Calificaciones: " + calificaciones);

        // Un ArrayList también puede guardar objetos de nuestras clases.
        Cliente c1  = new Cliente();
        c1.setNombre("Laura");
        c1.setCorreo("laura@unam.mx");

        clientes.add(c1);
        clientes.add(new Cliente());

        System.out.println("clientes: " + clientes);

        // Acceso con get(indice); a diferencia de los arreglos no se usa [1]. Los índices inician en 0.
        System.out.println("Segundo estudiante: " + estudiantes.get(1));
        System.out.println("Primer elemento: "+calificaciones.get(0));

        // getFirst() y getLast() se agregaron en Java 21, por lo que no están disponibles en Java 17.

        // size() regresa la cantidad de elementos; el último está en size() - 1.
        System.out.println("Cantidad de estudiantes: " + estudiantes.size());
        System.out.println("Ultimo estudiante: "+ estudiantes.get(estudiantes.size()-1));
        // isEmpty() indica si la lista no tiene elementos.
        System.out.println("¿Lista vacía? " + estudiantes.isEmpty());

        // add(indice, elemento) es una sobrecarga que inserta entre elementos existentes.

        estudiantes.add(2, "Jair");
        calificaciones.add(1, 5.34);
        System.out.println("Estudiantes: " + estudiantes);
        System.out.println("Calificaciones: " + calificaciones);


        // Modificación con set(indice, elemento): reemplaza el valor de esa posición.
        estudiantes.set(2, "Mauricio");
        calificaciones.set(1, 8.12);
        System.out.println("Estudiantes: " + estudiantes);
        System.out.println("Calificaciones: " + calificaciones);

        // Eliminación con remove y sus sobrecargas.
        // remove(indice) regresa el elemento eliminado.
        System.out.println("Remove 2: "+estudiantes.remove(2));
        // remove(objeto) elimina la primera coincidencia y regresa true si la encontró.
        System.out.println("Remove Luis: "+estudiantes.remove("Luis"));
        System.out.println("Remove Luis: "+estudiantes.remove("LuisAntonio"));
        System.out.println("Estudiantes con remove: " + estudiantes);
        // estudiantes.remove(20) lanzaría IndexOutOfBoundsException porque el índice no existe.

        // remove(objeto) usa equals(): c2 es igual al segundo cliente, por eso lo elimina.
        Cliente c2  = new Cliente();
        System.out.println(clientes.remove(c2));
        System.out.println("Clientes con remove: " + clientes);

        // Al cambiar el correo de c2, equals() ya no encuentra coincidencias y no elimina nada.
        Cliente c3  = new Cliente();
        clientes.add(c3);
        System.out.println("Clientes con remove: " + clientes);
        c2.setCorreo("gmail.com");
        System.out.println(clientes.remove(c2));

        // Collections.sort() ordena los elementos de la lista.
        Collections.sort(estudiantes);
        System.out.println("Estudiantes: " + estudiantes);
        Collections.sort(calificaciones);
        System.out.println("Calificaciones: " + calificaciones);
        // Collections.sort(clientes) no compila: Cliente no define un orden natural (interfaz Comparable).

        // Búsqueda de elementos con contains() e indexOf().
        System.out.println("¿Contiene a Renata? " + estudiantes.contains("Renata"));
        System.out.println("Posición de Renata: " + estudiantes.indexOf("Renata"));

        // Recorre los elementos del ArrayList con un ciclo for e índice.
        System.out.println("\nRecorrido con for:");
        for (int i = 0; i < estudiantes.size(); i++) {
            System.out.println(i + ": " + estudiantes.get(i));
        }

        // Recorre los elementos con for-each y calcula el promedio.
        double suma = 0;
        for (Double calificacion : calificaciones) {
            suma += calificacion;
        }
        System.out.println("Promedio de calificaciones: " + (suma / calificaciones.size()));

        // Recorre la lista de objetos y usa sus getters.
        for (Cliente cliente : clientes) {
            System.out.println("Cliente: " + cliente.getNombre() + ", correo: " + cliente.getCorreo());
        }

        // clear() elimina todos los elementos.
        calificaciones.clear();
        System.out.println("Calificaciones después de clear(): " + calificaciones + ", ¿vacía? " + calificaciones.isEmpty());
    }
}
