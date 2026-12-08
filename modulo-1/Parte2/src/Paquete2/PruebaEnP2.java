package Paquete2;

import Paquete1.ClaseA;
import Paquete1.SubClaseA;

public class PruebaEnP2 {
    public static void main(String[] args) {
        System.out.println("PruebaEnP2");
        ClaseA obj1 = new ClaseA();
        SubClaseA obj2 = new SubClaseA();

        obj1.publico=9;
        obj1.metodoPublico();

        //obj1.protegido; aqui ya no tengo aceso a lo protegido
    }
}
