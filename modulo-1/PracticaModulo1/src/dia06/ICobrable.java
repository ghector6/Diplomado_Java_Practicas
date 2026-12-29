package dia06;

public interface ICobrable {
    double IVA = 0.16;
    double tarifaPorHora();
    default double calcularTotal(int horas){
        if(horas <= 0){
            throw new IllegalArgumentException("Las horas deben ser mayores que cero");
        }
        return (tarifaPorHora() * horas) * IVA + (tarifaPorHora() * horas);
    }
}
