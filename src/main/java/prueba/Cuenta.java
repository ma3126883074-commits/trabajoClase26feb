package prueba;

public class Cuenta {

    private int idCuenta;
    private double saldo;
    private String estado;

    public Cuenta(int idCuenta) {
        this.idCuenta = idCuenta;
        this.saldo = 0;
        this.estado = "ACTIVA";
    }

    public Cuenta(int idCuenta, double saldoInicial) {
        this.idCuenta = idCuenta;

        if (saldoInicial >= 0) {
            this.saldo = saldoInicial;
        } else {
            this.saldo = 0;
        }

        this.estado = "ACTIVA";
    }

    public void depositar(double monto) {
        if (estado.equals("ACTIVA") && monto > 0) {
            saldo += monto;
            System.out.println("Deposito realizado. Saldo actual: " + saldo);
        } else {
            System.out.println("No se pudo realizar el deposito.");
        }
    }

    public void retirar(double monto) {
        if (estado.equals("ACTIVA") && monto > 0 && saldo >= monto) {
            saldo -= monto;
            System.out.println("Retiro realizado. Saldo actual: " + saldo);
        } else {
            System.out.println("Fondos insuficientes o cuenta no activa.");
        }
    }

    public double consultarSaldo() {
        return saldo;
    }

    public void transferir(Cuenta destino, double monto) {

        if (estado.equals("ACTIVA") &&
                destino.estado.equals("ACTIVA") &&
                monto > 0 &&
                saldo >= monto) {

            saldo -= monto;
            destino.saldo += monto;

            System.out.println("Transferencia realizada.");
        } else {
            System.out.println("Error en la transferencia.");
        }
    }

    public void aplicarInteres(double tasa) {

        if (estado.equals("ACTIVA") && tasa >= 0) {

            double interes = saldo * tasa;
            saldo += interes;

            System.out.println("Interes aplicado: " + interes);
            System.out.println("Saldo actual: " + saldo);
        }
    }

    public void bloquear() {
        estado = "BLOQUEADA";
        System.out.println("Cuenta bloqueada.");
    }

    public void desbloquear() {
        estado = "ACTIVA";
        System.out.println("Cuenta desbloqueada.");
    }

    public void cerrarCuenta() {

        if (saldo == 0) {
            estado = "CERRADA";
            System.out.println("Cuenta cerrada.");
        } else {
            System.out.println("No se puede cerrar la cuenta porque tiene saldo.");
        }
    }

    public int getIdCuenta() {
        return idCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}