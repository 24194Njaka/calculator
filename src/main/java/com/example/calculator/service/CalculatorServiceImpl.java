package com.example.calculator.service;

import com.example.calculator.exception.DivisionByZeroException;
import com.example.calculator.model.CalculationResponse;
import org.springframework.stereotype.Service;

@Service
public class CalculatorServiceImpl implements CalculatorService {

    // -------------------------------------------------------
    // ADDITION : a + b
    // -------------------------------------------------------
    @Override
    public CalculationResponse add(double a, double b) {

        double result = a + b;

        CalculationResponse response = new CalculationResponse();
        response.setA(a);
        response.setB(b);
        response.setOperation("ADD");
        response.setResult(result);

        return response;
    }

    // -------------------------------------------------------
    // SOUSTRACTION : a - b
    // -------------------------------------------------------
    @Override
    public CalculationResponse subtract(double a, double b) {

        double result = a - b;

        CalculationResponse response = new CalculationResponse();
        response.setA(a);
        response.setB(b);
        response.setOperation("SUBTRACT");
        response.setResult(result);

        return response;
    }

    // -------------------------------------------------------
    // MULTIPLICATION : a * b
    // -------------------------------------------------------
    @Override
    public CalculationResponse multiply(double a, double b) {

        double result = a * b;

        CalculationResponse response = new CalculationResponse();
        response.setA(a);
        response.setB(b);
        response.setOperation("MULTIPLY");
        response.setResult(result);

        return response;
    }

    // -------------------------------------------------------
    // DIVISION : a / b
    // -------------------------------------------------------
    @Override
    public CalculationResponse divide(double a, double b) {

        // On ne peut pas diviser par zéro → on lance une erreur
        if (b == 0) {
            throw new DivisionByZeroException();
        }

        double result = a / b;

        CalculationResponse response = new CalculationResponse();
        response.setA(a);
        response.setB(b);
        response.setOperation("DIVIDE");
        response.setResult(result);

        return response;
    }
}