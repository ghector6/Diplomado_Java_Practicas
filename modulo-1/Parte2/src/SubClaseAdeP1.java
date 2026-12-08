import Paquete1.ClaseA;

public class SubClaseAdeP1 extends ClaseA {
    public void metodo(){
        this.publico=9;
        metodoPublico();

        //this.privado=2;
        //metodoPrivado();

        //Acceso a protegido
        protegido=9;
        metodoProtegido();
    }
}
