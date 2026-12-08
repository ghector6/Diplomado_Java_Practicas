public class Abstractos {
    public static void main(String[] args) {

        System.out.println("Prueba del Concepto de abstracto");

        for(int i = 0; i < args.length; i++){
            System.out.println(i + ": " + args[i]);
        }

        Cliente cliente = new Cliente();


        Conductor conductor = new Conductor();

        Usuario[] arreglo = new Usuario[3];
        arreglo[0] = conductor;
        arreglo[1] = cliente;

        Viaje viaje1 = new Viaje();
        viaje1.delete(); // aqui por ejemplo ya puedo usar el metodo de la interfas
        System.out.println(Viaje.DURACIONMAXIMA); // aqui estoy referenciando un atributo por clase que se vuelve de clase

        if(cliente.ping()){
            cliente.create();
            System.out.println("Se creo un cliente");

        }
        if(viaje1.ping()){
            viaje1.create();
            System.out.println("Se creo un viaje");
        }

        String str = Viaje.welcome(); // lo mando llamar a traves de la clase viaje pero tiene que ser estatico.
        System.out.println(str);
        System.out.println(Viaje.topViajes());





    }


}
