package Paquete1;

public class ClaseA {
    //Atributos
    public int publico;
    private int privado;
    protected int protegido;
   //Metodos
    public void metodoPublico(){
        System.out.println("MetodoPublico");
    }

    private void metodoPrivado(){
        System.out.println("MetodoPrivado");
    }

    protected void metodoProtegido(){
        System.out.println("MetodoProtegido");
    }
}
