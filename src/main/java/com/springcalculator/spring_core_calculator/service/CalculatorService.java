package com.springcalculator.spring_core_calculator.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class CalculatorService {
    
    private final Operation operation;

    @Autowired
    public CalculatorService(Operation operation) {
        this.operation = operation;
    }

    public void performOperations(double a, double b) {
        System.out.println("Addition: " + operation.add(a, b));
        System.out.println("Subtraction: " + operation.subtract(a, b));
        System.out.println("Multiplication: " + operation.multiply(a, b));
        try {
            System.out.println("Division: " + operation.divide(a, b));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
