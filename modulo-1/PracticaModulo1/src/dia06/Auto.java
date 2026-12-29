package dia06;

public class Auto extends Vehiculo {
    public Auto(String placa) {
        super(placa);
    }

    @Override
    public double tarifaPorHora() {
        return 25;
    }
    @Override
    public String toString() {
        return super.toString() + ", " +
                 "tarifa=" +tarifaPorHora() + "}";
    }
}
