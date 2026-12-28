package dia05;

public class Rectangulo extends Figura implements IEscalable {
    private double base;
    private double altura;

    public Rectangulo(double base, double altura){
        super("Rectángulo");
        this.base = base;
        this.altura = altura;
    }
    public  double area(){
        return base*altura;
    }
    public double perimetro(){
        return 2*(base+altura);
    }
    public void escalar(double factor){
        if(factorValido(factor)){
            base = base*factor;
            altura = altura*factor;
        }
    }






}
