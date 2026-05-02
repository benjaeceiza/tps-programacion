package tp1_poo.ejercicio_1;

public class CuentaBancaria {
    private double saldo;
    private String numeroCuenta;

  
    public CuentaBancaria(double saldo, String numeroCuenta) {
        this.saldo = saldo;
        this.numeroCuenta = numeroCuenta; 
    }

    public void depositar(double monto) {
    
        if (monto <= 0) {
            System.err.println("No se puede depositar un monto igual o menor a 0");
        } else {
            this.saldo += monto;
        }
    }

    public double getSaldo() {
       return this.saldo;
    }
}