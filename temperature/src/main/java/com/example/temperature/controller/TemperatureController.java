package com.example.temperature.controller;

import com.example.temperature.service.TemperatureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TemperatureController {

    @Autowired
    private TemperatureService service;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/convert")
    public String convert(@RequestParam double value, @RequestParam String scale, Model model) {
        model.addAttribute("inputValue", value);
        model.addAttribute("inputScale", scale);

        switch (scale) {
            case "C":
                model.addAttribute("fahrenheit", service.celsiusToFahrenheit(value));
                model.addAttribute("kelvin", service.celsiusToKelvin(value));
                break;
            case "F":
                model.addAttribute("celsius", service.fahrenheitToCelsius(value));
                model.addAttribute("kelvin", service.fahrenheitToKelvin(value));
                break;
            case "K":
                model.addAttribute("celsius", service.kelvinToCelsius(value));
                model.addAttribute("fahrenheit", service.kelvinToFahrenheit(value));
                break;
        }
        return "result";
    }
}
