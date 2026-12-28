package dia05;

public interface IEscalable {
    public static final double FACTOR_MAXIMO = 3.;
    void escalar(double factor);
    default boolean factorValido(double factor){
        if(factor>0 && factor<=FACTOR_MAXIMO){
            return true;
        }
        throw new IllegalArgumentException("Factor fuera de rango: " + factor);
    }

}
