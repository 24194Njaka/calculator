package com.example.calculator.controller;

import com.example.calculator.model.CalculationRequest;
import com.example.calculator.model.CalculationResponse;
import com.example.calculator.service.CalculatorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/calculator")
public class CalculatorController {

    private final CalculatorService calculatorService;

    // injection par constructeur (remplace @RequiredArgsConstructor)
    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @PostMapping("/add")
    public ResponseEntity<CalculationResponse> add(@RequestBody CalculationRequest req) {
        return ResponseEntity.ok(calculatorService.add(req.getA(), req.getB()));
    }

    @PostMapping("/subtract")
    public ResponseEntity<CalculationResponse> subtract(@RequestBody CalculationRequest req) {
        return ResponseEntity.ok(calculatorService.subtract(req.getA(), req.getB()));
    }

    @PostMapping("/multiply")
    public ResponseEntity<CalculationResponse> multiply(@RequestBody CalculationRequest req) {
        return ResponseEntity.ok(calculatorService.multiply(req.getA(), req.getB()));
    }

    @PostMapping("/divide")
    public ResponseEntity<CalculationResponse> divide(@RequestBody CalculationRequest req) {
        return ResponseEntity.ok(calculatorService.divide(req.getA(), req.getB()));
    }
}
