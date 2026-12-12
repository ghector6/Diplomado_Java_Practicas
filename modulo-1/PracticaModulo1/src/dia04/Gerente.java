package dia04;

public class Gerente extends Empleado {
    private double bono;

    public Gerente(String nombre, double sueldoBase, double bono){
        super(nombre, sueldoBase);
        this.bono = bono;
    }
    @Override
    public double calcularSueldo(){
        return super.calcularSueldo() + bono;
    };


    @Override
    public String toString() {
        return  super.toString() +
                " Gerente{" +
                "bono=" + bono +
                '}';
    }
}
