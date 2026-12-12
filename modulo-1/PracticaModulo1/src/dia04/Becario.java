package dia04;

public final class Becario extends Empleado {
    private static final int APOYO = 6000;
    public Becario(String nombre){
        super(nombre, APOYO);
    }

    @Override
    public double calcularSueldo(int horasExtra){
        return calcularSueldo();
    }
}
