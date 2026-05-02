package tp4_excepciones.ejercicio_3;

public class CuentaBancaria {

    private int numeroCuenta;
    private double saldo;

    public CuentaBancaria(int numeroCuenta, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    public void retirar(double monto) throws SaldoInsuficienteException {
        if (monto > saldo) {
           
            throw new SaldoInsuficienteException("Error: Saldo insuficiente. Tenes $"
                    + saldo + " e intentaste retirar $" + monto);
        }

        saldo -= monto;
        System.out.println("Retiro exitoso. Saldo restante: $" + saldo);
    }

    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria(111, 2000);

        try {
           
            cuenta.retirar(5000);
        } catch (SaldoInsuficienteException e) {
            
            System.out.println(e.getMessage());
        }
    }
}