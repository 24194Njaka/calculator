package com.example.calculator.model;

public class CalculationRequest {

    private double a;
    private double b;

    public CalculationRequest() {}

    public CalculationRequest(double a, double b) {
        this.a = a;
        this.b = b;
    }

    public double getA() { return a; }
    public void setA(double a) { this.a = a; }

    public double getB() { return b; }
    public void setB(double b) { this.b = b; }
}
