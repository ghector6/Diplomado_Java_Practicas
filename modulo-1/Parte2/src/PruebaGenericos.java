import Paquete1.ClaseA;
import Paquete2.SubClaseAP1;

public class PruebaGenericos {
    public static void main(String[] args) {
        System.out.println("PruebaGenericos");
        ClaseGenerica<String, String> objetoG1 = new ClaseGenerica<>();
        objetoG1.aEntero=1;
        objetoG1.atributoGenerico="Hola;";
        objetoG1.atributoGenerico2="Mundo";
        objetoG1.metodoImprime();
        System.out.println(objetoG1.metodoCompara("Mundo"));

        ClaseGenerica<Cliente, Cliente> objetoG2 = new ClaseGenerica<>();
        objetoG2.aEntero=2;
        objetoG2.atributoGenerico= new Cliente();
        objetoG2.atributoGenerico2= new Cliente();
        objetoG2.atributoGenerico.setNombreCompleto("Juan");
        objetoG2.atributoGenerico.setEdad(25);
        objetoG2.atributoGenerico.setCorreo("123456789");

        objetoG2.atributoGenerico2.setNombreCompleto("Juan");
        objetoG2.atributoGenerico2.setEdad(25);
        objetoG2.atributoGenerico2.setCorreo("123456789");
        objetoG2.metodoImprime();
        System.out.println(objetoG2.metodoCompara(objetoG2.atributoGenerico2));

        ClaseGenerica<Double,Double> objetoG3 = new ClaseGenerica<>();//sitnaxis simplificada
        objetoG3.aEntero=3;
        objetoG3.atributoGenerico = 5.5;
        objetoG3.atributoGenerico2 = 5.5;
        objetoG3.metodoImprime();
        System.out.println(objetoG3.metodoCompara(5.6));






    }
}
