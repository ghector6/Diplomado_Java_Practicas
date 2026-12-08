public class Cuenta {

    // Atributos privados: solo la clase puede modificarlos directamente.
    private double saldo;
    private int numero;
    private String titular;

    // Constructor con valores iniciales.
    public Cuenta() {
        this.saldo = 0;
        this.numero = 0;
        this.titular = "Por definir";
    }

    // Constructor que busca una cuenta simulando una consulta.
    public Cuenta(int numeroDeCuenta) {
        this(); // Llama primero al constructor sin parámetros.

        switch (numeroDeCuenta) {
            case 123:
                this.numero = 123;
                this.titular = "Alejandro";
                this.saldo = 50;
                break;

            case 456:
                this.numero = 456;
                this.titular = "Cesar";
                this.saldo = 100;
                break;

            case 789:
                this.numero = 789;
                this.titular = "Eligio";
                this.saldo = 150;
                break;
        }
    }

    // Regresa el saldo actual sin permitir modificarlo directamente.
    public double getSaldo() {
        return this.saldo;
    }

    public int getNumero() {
        return this.numero;
    }

    // Solo acepta números de cuenta positivos.
    public void setNumero(int numero) {
        if (numero > 0) {
            this.numero = numero;
        }
    }

    // Regresa el nombre en mayúsculas.
    public String getTitular() {
        return this.titular.toUpperCase();
    }

    // Solo acepta nombres de al menos tres caracteres.
    public void setTitular(String titular) {
        if (titular != null && titular.length() >= 3) {
            this.titular = titular;
        }
    }

    /*
     * Deposita dinero.
     *  1 = depósito exitoso.
     * -1 = cantidad inválida.
     */
    public int aportarSaldo(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            return 1;
        }

        return -1;
    }

    /*
     * Retira dinero.
     *   1 = retiro exitoso.
     *  -1 = monto inválido.
     * -55 = saldo insuficiente.
     * -10 = el monto no es múltiplo de 100.
     */
    public int retirar(double monto) {
        if (monto <= 0) {
            return -1;
        }

        if (this.saldo < monto) {
            return -55;
        }

        if (monto % 100 != 0) {
            return -10;
        }

        this.saldo -= monto;
        return 1;
    }

    /*
     * Transfiere dinero entre dos objetos Cuenta.
     *  1 = transferencia exitosa.
     * -1 = monto inválido.
     * -2 = cuenta de destino inválida.
     * -55 = saldo insuficiente.
     */
    public int transferir(double monto, Cuenta cuentaDestino) {
        if (monto <= 0) {
            return -1;
        }

        if (cuentaDestino == null || cuentaDestino == this) {
            return -2;
        }

        if (this.saldo < monto) {
            return -55;
        }

        // Se descuenta del origen y se deposita en el destino.
        this.saldo -= monto;
        cuentaDestino.aportarSaldo(monto);

        return 1;
    }

    // Define cómo se muestra el objeto al imprimirlo.
    @Override
    public String toString() {
        return "Cuenta " + this.numero
                + " - " + this.titular
                + " - $" + this.saldo;
    }
}