package com.example.calculator.service;

import com.example.calculator.model.CalculationResponse;


public interface CalculatorService {


    CalculationResponse add(double a, double b);

    CalculationResponse subtract(double a, double b);


    CalculationResponse multiply(double a, double b);

    /**
     * Divise a par b.
     * @throws com.example.calculator.exception.DivisionByZeroException si b == 0
     */
    CalculationResponse divide(double a, double b);
}
