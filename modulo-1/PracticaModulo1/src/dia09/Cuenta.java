package dia09;

public class Cuenta {
    private String titular;
    private double saldo;
    public Cuenta(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar(double monto){
        saldo = saldo + monto;
    }

    public String getTitular() {
        return titular;
    }
    public double getSaldo() {
        return saldo;
    }
}
