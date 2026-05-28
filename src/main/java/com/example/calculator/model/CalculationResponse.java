package com.example.calculator.model;

public class CalculationResponse {

    private double a;
    private double b;
    private String operation;
    private double result;

    public CalculationResponse() {}

    public CalculationResponse(double a, double b, String operation, double result) {
        this.a = a;
        this.b = b;
        this.operation = operation;
        this.result = result;
    }

    // ── Builder interne ───────────────────────────────────────────────
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private double a, b, result;
        private String operation;

        public Builder a(double a)               { this.a = a;             return this; }
        public Builder b(double b)               { this.b = b;             return this; }
        public Builder operation(String op)      { this.operation = op;    return this; }
        public Builder result(double result)     { this.result = result;   return this; }

        public CalculationResponse build() {
            return new CalculationResponse(a, b, operation, result);
        }
    }

    // ── Getters / Setters ─────────────────────────────────────────────
    public double getA()          { return a; }
    public void   setA(double a)  { this.a = a; }

    public double getB()          { return b; }
    public void   setB(double b)  { this.b = b; }

    public String getOperation()             { return operation; }
    public void   setOperation(String op)    { this.operation = op; }

    public double getResult()               { return result; }
    public void   setResult(double result)  { this.result = result; }
}
