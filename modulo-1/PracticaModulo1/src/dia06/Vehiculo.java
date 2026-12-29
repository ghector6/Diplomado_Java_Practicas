package dia06;

public abstract class Vehiculo implements ICobrable {
    private String placa;
    public Vehiculo(String placa) {
        this.setPlaca(placa);
    }

    public final String getPlaca() {
        return placa;
    }
    public final void setPlaca(String placa) {
        this.placa = placa;
    }

    @Override
    public String toString() {
        return "Vehiculo{" +
                "placa='" + placa + '\'' +
                ", tarifa=" + this.tarifaPorHora() +
                '}';
    }
}
