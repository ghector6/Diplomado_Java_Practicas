package dia05;

public class Circulo extends Figura{
    private double radio;

    public Circulo(double radio){
        super("Circulo");
        this.radio = radio;
    }

    @Override
    public double area() {
        return Math.PI * Math.sqrt(radio);
    }
    @Override
    public double perimetro() {
        return 2 * Math.PI * radio;
    }
}
