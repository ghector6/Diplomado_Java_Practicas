public class Herencia {
    public static void main (String[] args){
        System.out.println("Herencia");

        // Usuario es abstracta: new Usuario() no compila, por eso se instancian sus subclases.
        Cliente objeto1 = new Cliente();
        objeto1.setEdad(30);
        objeto1.setCorreo("laura@unam.mx");
        System.out.println("Objeto 1: " + objeto1);

        // Instanciación con el constructor sobrecargado que usa super(nombre).
        Cliente objeto2 = new Cliente("Mandi", 2, 350.50);
        objeto2.setEdad(22);
        System.out.println("Objeto 2: " + objeto2);
        // getCorreo() se hereda de Usuario y getPlan() es propio de Cliente.
        System.out.println(objeto2.getCorreo());
        System.out.println(objeto2.getPlan());

        // setEdad() sobrescrito en Conductor: con 19 años asigna el mínimo de 25.
        Conductor objeto3 = new Conductor("Hector", "LIC-2026");
        objeto3.setEdad(19);
        System.out.println("Objeto 3: " + objeto3);

        // Método final heredado de Usuario: Conductor lo usa, pero no puede sobrescribirlo.
        objeto3.setNombreCompleto("Hector Perez");
        System.out.println("Nombre completo: " + objeto3.getNombreCompleto());

        System.out.println("===================");
        System.out.println("\nfinal");
        final int iva = 16; // se estila que esten escritas en mayusculas
        System.out.println("iva: "+ iva);
        //iva = 15; esto ya no se puede.
        // Conductor es una clase final: "class ConductorEspecial extends Conductor" no compila.

        System.out.println("===================");
        System.out.println("\nequals");
        Cliente objeto5 = new Cliente();
        Cliente objeto6 = new Cliente();
        // == compara referencias; equals() sobrescrito compara el contenido.
        System.out.println("objeto5 == objeto6: " + (objeto5 == objeto6));
        System.out.println("objeto5.equals(objeto6): " + objeto5.equals(objeto6));
        System.out.println("objeto1.equals(objeto5): " + objeto1.equals(objeto5));

        System.out.println("===================");
        System.out.println("\nPolimorfismo");
        // Una referencia de tipo Usuario puede apuntar a un objeto Cliente.
        Usuario objeto4 = new Cliente();
        System.out.println("Objeto4 " + objeto4);

        // Un arreglo de la clase padre puede guardar objetos de sus subclases.
        Usuario[] personas = new Usuario[4];
        personas[0] = new Cliente("Carlo", 1, 100);
        personas[1] = new Conductor("Mandi", "LIC-1001");
        personas[2] = new Cliente("Hector", 3, 500);
        personas[3] = new Conductor();

        for (int i = 0; i < personas.length; i++){
            // Se ejecuta la versión de setEdad() y toString() del tipo real del objeto.
            personas[i].setEdad(20);
            System.out.println(personas[i]);
            // Método abstracto invocado mediante la referencia de la clase padre.
            System.out.println("Alta en BDD: " + personas[i].altaEnBDD());
        }

        System.out.println("===================");
        System.out.println("\nInterfaces");
        // Una referencia de tipo interfaz puede apuntar a cualquier clase que la implemente.
        ICrud crud = objeto3;
        crud.read();
        System.out.println("Tiempo máximo permitido: " + ICrud.TIEMPOMAX + " ms");
        // ping() es un método default heredado de ICrud.
        if (crud.ping()) {
            System.out.println("Servidor disponible. Registro creado: " + crud.create());
        } else {
            System.out.println("El servidor superó el tiempo máximo de respuesta.");
        }
    }
}
