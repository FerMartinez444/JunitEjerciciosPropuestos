package Ejercicio1;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CuentaBancariaTest {
    @Test
    void cuentaNuevaDeberiaTenerSaldoCero(){
        CuentaBancaria cuenta = new CuentaBancaria();
        double saldo = cuenta.getSaldo();
        assertEquals(0.0, saldo);
    }

    @Test
    void deberiaAumentarSaldoAlDepositar(){
        CuentaBancaria cuenta = new CuentaBancaria();
        cuenta.depositar(100.0);
        assertEquals(100.0, cuenta.getSaldo());
    }

    @Test
    void deberiaDisminuirSaldoAlRetirar(){
        CuentaBancaria cuenta = new CuentaBancaria(200.0);
        cuenta.retirar(50.0);
        assertEquals(150.0,cuenta.getSaldo());
    }

    @Test
    void deberiaLanzarExcepcionAlRetirarMasDelSaldoDisponible(){
        CuentaBancaria cuenta = new CuentaBancaria(100.0);
        assertThrows(IllegalArgumentException.class, () -> {cuenta.retirar(150.0);}, "Saldo no disponible");
    }
}
