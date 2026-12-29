package dia06;

public final class Motocicleta extends Vehiculo {
    public Motocicleta(String placa) {
        super(placa);
    }

    @Override
    public double tarifaPorHora() {
        return 10;
    }
    @Override
    public String toString() {
        return super.toString() + ", " +
                tarifaPorHora() + "}";
    }
}
