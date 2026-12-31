package dia09;

public class Cajero {
    public static void retirarDosVeces(Cuenta cuenta, double monto) throws SaldoInsuficienteExcepcion {
        cuenta.retirar(monto);
        System.out.println("Primer retiro correcto, saldo: " + cuenta.getSaldo());
        cuenta.retirar(monto);
        System.out.println("Segundo retiro correcto");
    }

    public static void main(String[] args) {
        Cuenta ana = new Cuenta("Ana", 1000);
        ana.depositar(500);
        System.out.println("Saldo después del depósito: " + ana.getSaldo());
        try{
            retirarDosVeces(ana,1000);
        }catch (SaldoInsuficienteExcepcion ex){
            System.out.println("Error: " + ex.getMessage());
        }finally {
            System.out.println("Saldo final: " + ana.getSaldo());
        }
        try{
            ana.depositar(-20);
        }catch (MontoInvalidoExcepcion ex){
            System.out.println("Error: " + ex.getMessage());
        }
    }
}
