public class OperacionesBancarias {

    public static void main(String[] args) {

        System.out.println("Simulación de operaciones bancarias\n");

        // Creación de objetos mediante diferentes constructores.
        Cuenta cuentaAlejandro = new Cuenta(123);
        Cuenta cuentaCesar = new Cuenta(456);
        Cuenta cuentaX = new Cuenta();

        System.out.println("Estado inicial:");
        System.out.println(cuentaAlejandro);
        System.out.println(cuentaCesar);
        System.out.println(cuentaX);

        // Probamos las validaciones de los setters.
        cuentaX.setTitular("El");   // No cambia porque tiene menos de 3 caracteres.
        cuentaX.setNumero(-999);    // No cambia porque el número no es positivo.

        System.out.println("\nCuenta X después de usar los setters:");
        System.out.println(cuentaX);

        // Prueba de depósito.
        double monto = 200;
        int resultado = cuentaAlejandro.aportarSaldo(monto);

        System.out.println("\nDepositando $" + monto + " en la cuenta de Alejandro:");

        if (resultado == 1) {
            System.out.println("Depósito realizado correctamente.");
        } else {
            System.out.println("No se pudo depositar: cantidad inválida.");
        }

        System.out.println(cuentaAlejandro);

        // Prueba de retiro.
        monto = 100;
        resultado = cuentaCesar.retirar(monto);

        System.out.println("\nRetirando $" + monto + " de la cuenta de Cesar:");

        if (resultado == 1) {
            System.out.println("Retiro realizado correctamente.");
        } else if (resultado == -1) {
            System.out.println("No se pudo retirar: monto inválido.");
        } else if (resultado == -55) {
            System.out.println("No se pudo retirar: saldo insuficiente.");
        } else if (resultado == -10) {
            System.out.println("No se pudo retirar: el monto debe ser múltiplo de 100.");
        }

        System.out.println(cuentaCesar);

        // Prueba de transferencia.
        monto = 50;
        resultado = cuentaAlejandro.transferir(monto, cuentaCesar);

        System.out.println(
                "\nTransfiriendo $" + monto
                        + " de Alejandro a Cesar:"
        );

        if (resultado == 1) {
            System.out.println("Transferencia realizada correctamente.");
        } else if (resultado == -1) {
            System.out.println("No se pudo transferir: monto inválido.");
        } else if (resultado == -2) {
            System.out.println("No se pudo transferir: cuenta de destino inválida.");
        } else if (resultado == -55) {
            System.out.println("No se pudo transferir: saldo insuficiente.");
        }

        System.out.println("\nEstado final:");
        System.out.println(cuentaAlejandro);
        System.out.println(cuentaCesar);
    }
}