package com.example.temperature.service;

import org.springframework.stereotype.Service;

@Service
public class TemperatureService {
    public double celsiusToFahrenheit(double c) {
        return 9.0 / 5 * c + 32;
    }

    public double fahrenheitToCelsius(double f) {
        return 5.0 / 9 * (f - 32);
    }

    public double celsiusToKelvin(double c) {
        return c + 273.15;
    }

    public double kelvinToCelsius(double k) {
        return k - 273.15;
    }

    public double fahrenheitToKelvin(double f) {
        return (5.0 / 9) * (f - 32) + 273.15;
    }

    public double kelvinToFahrenheit(double k) {
        return (9.0 / 5) * (k - 273.15) + 32;
    }
}
