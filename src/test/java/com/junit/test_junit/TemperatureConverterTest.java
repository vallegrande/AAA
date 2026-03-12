package com.junit.test_junit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Apliqué el patrón AAA (Arrange - Act - Assert) para probar mi TemperatureConverter.
 * Cada test tiene tres fases bien separadas:
 * - Arrange: preparo los datos de entrada.
 * - Act:     ejecuto el método que quiero probar.
 * - Assert:  verifico que el resultado sea el esperado.
 */
class TemperatureConverterTest {

    // Declaro el conversor como campo para reutilizarlo en todos los tests
    private TemperatureConverter converter;

    /**
     * Se ejecuta antes de cada test para crear una instancia limpia del conversor,
     * así cada prueba parte de un estado fresco sin depender de las demás.
     */
    @BeforeEach
    void setUp() {
        converter = new TemperatureConverter();
    }

    @Test
    void testCelsiusToFahrenheit() {
        // Arrange: defino una temperatura en Celsius (punto de ebullición del agua)
        double celsius = 100.0;

        // Act: convierto a Fahrenheit
        double result = converter.celsiusToFahrenheit(celsius);

        // Assert: 100°C equivale a 212°F
        assertEquals(212.0, result);
        
    }

    @Test
    void testFahrenheitToCelsius() {
        // Arrange: defino una temperatura en Fahrenheit (punto de congelación del agua)
        double fahrenheit = 32.0;

        // Act: convierto a Celsius
        double result = converter.fahrenheitToCelsius(fahrenheit);

        // Assert: 32°F equivale a 0°C
        assertEquals(0.0, result);
    }

    @Test
    void testCelsiusToKelvin() {
        // Arrange: uso el cero absoluto en Celsius
        double celsius = 0.0;

        // Act: convierto a Kelvin
        double result = converter.celsiusToKelvin(celsius);

        // Assert: 0°C equivale a 273.15 K
        assertEquals(273.15, result);
    }

    @Test
    void testKelvinToCelsius() {
        // Arrange: defino una temperatura en Kelvin
        double kelvin = 373.15;

        // Act: convierto a Celsius
        double result = converter.kelvinToCelsius(kelvin);

        // Assert: 373.15 K equivale a 100°C (punto de ebullición)
        assertEquals(100.0, result, 0.0001);
    }

    @Test
    void testKelvinNegativoLanzaExcepcion() {
        // Arrange: un valor negativo en Kelvin es físicamente imposible
        double kelvin = -5.0;

        // Act & Assert: verifico que se lanza IllegalArgumentException.
        // Combino Act y Assert porque assertThrows ejecuta y captura la excepción a la vez.
        assertThrows(IllegalArgumentException.class, () -> converter.kelvinToCelsius(kelvin));
    }
}
