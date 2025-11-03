package com.springcalculator.spring_core_calculator.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import com.springcalculator.spring_core_calculator.service.CalculatorService;

@Configuration
@ComponentScan(basePackages = "com.springcalculator.spring_core_calculator")
public class AppConfig {
    
}
