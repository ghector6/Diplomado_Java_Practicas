package Paquete2;

import Paquete1.ClaseA;

public class SubClaseAP1 extends ClaseA {
    Integer inte = 7;

    public void metodo(){
        this.publico=9;
        //No puedo
        //no puedo this.privado=9;

        this.protegido=9;
        this.metodoProtegido();

    }
}
