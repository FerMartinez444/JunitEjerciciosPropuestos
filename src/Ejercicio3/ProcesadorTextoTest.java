package Ejercicio3;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProcesadorTextoTest {
    @Test
    void deberiaLanzarExcepcionSiElTextoEsNulo(){
        ProcesadorTexto procesador = new ProcesadorTexto();

        assertThrows(IllegalArgumentException.class, () -> {
            procesador.getLongitud(null);
        });
    }
}
