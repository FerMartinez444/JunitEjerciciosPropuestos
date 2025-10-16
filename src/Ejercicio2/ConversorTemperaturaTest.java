package Ejercicio2;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ConversorTemperaturaTest {

    @Test
    void deberiaConvertirCeroCelsiusA32F(){
        ConversorTemperatura conversor = new ConversorTemperatura();
        double fahrenheit = conversor.convertirCelsiusAFahrenheit(0.0);
        assertEquals(32.0,fahrenheit);
    }

    @Test
    void deberiaConvertirPuntoDeEbullicionCorrectamente(){
        ConversorTemperatura conversor = new ConversorTemperatura();
        double fahrenheit = conversor.convertirCelsiusAFahrenheit(100.0);
        assertEquals(212.0,fahrenheit);
    }

    @Test
    void deberiaConvertirTemperaturaNegativaCorrectamente(){
        ConversorTemperatura conversor = new ConversorTemperatura();
        double fahrenheit = conversor.convertirCelsiusAFahrenheit(-10.0);
        assertEquals(14.0,fahrenheit);
    }
}
