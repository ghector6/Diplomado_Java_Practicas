package dia05;

public interface IEscalable {
    double FACTOR_MAXIMO = 3.;
    void escalar(double factor);
    default boolean factorValido(double factor){
        return factor > 0 && factor <= FACTOR_MAXIMO;
    }

}
