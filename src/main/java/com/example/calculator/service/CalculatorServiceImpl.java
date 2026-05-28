package com.example.calculator.service;

import com.example.calculator.exception.DivisionByZeroException;
import com.example.calculator.model.CalculationResponse;
import org.springframework.stereotype.Service;

@Service
public class CalculatorServiceImpl implements CalculatorService {

    @Override
    public CalculationResponse add(double a, double b) {
        return build(a, b, "ADD", a + b);
    }

    @Override
    public CalculationResponse subtract(double a, double b) {
        return build(a, b, "SUBTRACT", a - b);
    }

    @Override
    public CalculationResponse multiply(double a, double b) {
        return build(a, b, "MULTIPLY", a * b);
    }

    @Override
    public CalculationResponse divide(double a, double b) {
        if (b == 0) throw new DivisionByZeroException();
        return build(a, b, "DIVIDE", a / b);
    }

    private CalculationResponse build(double a, double b, String op, double result) {
        return CalculationResponse.builder()
                .a(a).b(b).operation(op).result(result).build();
    }
}
