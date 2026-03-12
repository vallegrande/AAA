package com.junit.test_junit;

public class TemperatureConverter {

    public double celsiusToFahrenheit(double celsius) {
        return celsius * 9.0 / 5.0 + 32;
    }

    public double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5.0 / 9.0;
    }

    public double celsiusToKelvin(double celsius) {
        return celsius + 273.15;
    }

    public double kelvinToCelsius(double kelvin) {
        if (kelvin < 0) throw new IllegalArgumentException("El valor en Kelvin no puede ser negativo");
        return kelvin - 273.15;
    }
}
