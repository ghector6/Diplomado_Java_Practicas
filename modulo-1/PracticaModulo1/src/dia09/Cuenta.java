package dia09;

public class Cuenta {
    private String titular;
    private double saldo;
    public Cuenta(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar(double monto){
        if(monto <= 0){
            throw new MontoInvalidoExcepcion("El depósito debe ser mayor que cero");
        }
        saldo = saldo + monto;
    }
    public void retirar(double monto) throws SaldoInsuficienteExcepcion, MontoInvalidoExcepcion {
        if(monto > saldo){
            throw new SaldoInsuficienteExcepcion("Saldo insuficiente: disponible " + saldo + ", solicitado " + monto);
        }
        else if(monto <= 0){
           throw new MontoInvalidoExcepcion("El retiro debe ser mayor que cero");
        }
        saldo -= monto;
    }
    public String getTitular() {
        return titular;
    }
    public double getSaldo() {
        return saldo;
    }
}
