package dia05;

public abstract class Figura {
    private String nombre;

    public Figura(String nombre){
        setNombre(nombre);
    }
    public abstract double area();
    public abstract double perimetro();
    public void describir(){
        System.out.printf(getNombre() +" -> área: %.2f, ",area());
        System.out.printf("perímetro: %.2f\n",perimetro());
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public String getNombre(){
        return nombre;
    }


}
