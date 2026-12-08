package Paquete1;

public class Prueba1 {
    public static void main(String[] args) {
        System.out.println("Prueba en primer paquete");
        ClaseA obj1 = new ClaseA();
        SubClaseA obj2 = new SubClaseA();

        obj1.publico=1;
        obj1.metodoPublico();
        obj1.metodoProtegido();
        obj1.protegido=9;
        obj2.metodoProtegido();
        // no acceso a lo privado

        obj2.metodoPublico();
        obj2.protegido=9;
        obj2.metodoProtegido();
        obj2.publico=9;
        obj2.metodoProtegido();

        //obj2.privado=8; no tengo acceso a este
    }
}
