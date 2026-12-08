package Paquete1;

public class SubClaseA extends ClaseA{
    public void metodo(){
        this.publico = 1;
        metodoPublico();

        //Acceso a lo privado
        //NO this.privado = 2;
        //No this.metodoPrivado();

        //Protegido
        protegido = 3;
        metodoProtegido();
    }



}
