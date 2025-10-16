package Ejercicio1;

public class CuentaBancaria {
    private double saldo;

    public CuentaBancaria(){
        this.saldo = 0.0;
    }

    public CuentaBancaria(Double saldo){
        this.saldo = saldo;
    }

    public double getSaldo(){
        return this.saldo;
    }

    public void depositar(double monto){
        this.saldo += monto;
    }

    public void retirar(double monto){
        if(monto>this.saldo){
            throw new IllegalArgumentException("Fondo insuficiente");
        }
        this.saldo -= monto;
    }


}
