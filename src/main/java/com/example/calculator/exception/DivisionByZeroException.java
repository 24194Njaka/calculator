package com.example.calculator.exception;

/**
 * Exception levée lors d'une tentative de division par zéro.
 */
public class DivisionByZeroException extends RuntimeException {

    public DivisionByZeroException() {
        super("Division par zéro impossible : le diviseur (b) ne peut pas être 0.");
    }

    public DivisionByZeroException(String message) {
        super(message);
    }
}
