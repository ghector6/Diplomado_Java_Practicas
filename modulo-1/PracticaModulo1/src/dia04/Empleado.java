package dia04;

public class Empleado {
    private String nombre;
    private double sueldoBase;

    public Empleado(String nombre, double sueldoBase){
        setNombre(nombre);
        setSueldoBase(sueldoBase);
    }


    //Métodos
    public double calcularSueldo(){
        return getSueldoBase();
    };
    public double calcularSueldo(int horasExtra){
        double  precioHoraExtra= 150.00;
        return calcularSueldo() + (horasExtra * precioHoraExtra);
    };

    //Getters and Setters
    public final String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSueldoBase() {
        return sueldoBase;
    }

    public void setSueldoBase(double sueldoBase) {
        this.sueldoBase = sueldoBase;
    }

    @Override
    public String toString() {
        return "Empleado{" +
                "nombre='" + getNombre() + '\'' +
                ", sueldo=" + calcularSueldo()  +
                '}';
    }
}
