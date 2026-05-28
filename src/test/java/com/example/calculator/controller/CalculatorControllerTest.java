package com.example.calculator.controller;

import com.example.calculator.exception.DivisionByZeroException;
import com.example.calculator.model.CalculationRequest;
import com.example.calculator.model.CalculationResponse;
import com.example.calculator.service.CalculatorService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Tests d'intégration du contrôleur via MockMvc.
 * Le service est mocké — on teste uniquement la couche HTTP.
 */
@WebMvcTest(CalculatorController.class)
class CalculatorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CalculatorService calculatorService;

    @Autowired
    private ObjectMapper objectMapper;

    private static final String BASE_URL = "/api/v1/calculator";

    // ====================================================================
    //  ADDITION
    // ====================================================================
    @Nested
    @DisplayName("POST /add")
    class AddEndpointTests {

        @Test
        @DisplayName("Doit retourner 200 et le résultat correct")
        void add_validRequest_returns200WithResult() throws Exception {
            CalculationRequest req = new CalculationRequest(3, 5);
            CalculationResponse res = CalculationResponse.builder()
                    .a(3).b(5).operation("ADD").result(8).build();

            when(calculatorService.add(3, 5)).thenReturn(res);

            mockMvc.perform(post(BASE_URL + "/add")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(req)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.result").value(8.0))
                    .andExpect(jsonPath("$.operation").value("ADD"))
                    .andExpect(jsonPath("$.a").value(3.0))
                    .andExpect(jsonPath("$.b").value(5.0));
        }

        @Test
        @DisplayName("Doit appeler calculatorService.add une seule fois")
        void add_validRequest_callsServiceOnce() throws Exception {
            CalculationRequest req = new CalculationRequest(1, 2);
            CalculationResponse res = CalculationResponse.builder()
                    .a(1).b(2).operation("ADD").result(3).build();

            when(calculatorService.add(1, 2)).thenReturn(res);

            mockMvc.perform(post(BASE_URL + "/add")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(req)))
                    .andExpect(status().isOk());

            verify(calculatorService, times(1)).add(1, 2);
        }

        @Test
        @DisplayName("Doit retourner 200 avec nombres négatifs")
        void add_negativeNumbers_returns200() throws Exception {
            CalculationRequest req = new CalculationRequest(-3, -5);
            CalculationResponse res = CalculationResponse.builder()
                    .a(-3).b(-5).operation("ADD").result(-8).build();

            when(calculatorService.add(-3, -5)).thenReturn(res);

            mockMvc.perform(post(BASE_URL + "/add")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(req)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.result").value(-8.0));
        }

        @Test
        @DisplayName("Content-Type de la réponse est application/json")
        void add_validRequest_returnsJsonContentType() throws Exception {
            CalculationRequest req = new CalculationRequest(1, 1);
            CalculationResponse res = CalculationResponse.builder()
                    .a(1).b(1).operation("ADD").result(2).build();

            when(calculatorService.add(1, 1)).thenReturn(res);

            mockMvc.perform(post(BASE_URL + "/add")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(req)))
                    .andExpect(content().contentType(MediaType.APPLICATION_JSON));
        }
    }

    // ====================================================================
    //  SOUSTRACTION
    // ====================================================================
    @Nested
    @DisplayName("POST /subtract")
    class SubtractEndpointTests {

        @Test
        @DisplayName("Doit retourner 200 et le résultat correct")
        void subtract_validRequest_returns200WithResult() throws Exception {
            CalculationRequest req = new CalculationRequest(10, 4);
            CalculationResponse res = CalculationResponse.builder()
                    .a(10).b(4).operation("SUBTRACT").result(6).build();

            when(calculatorService.subtract(10, 4)).thenReturn(res);

            mockMvc.perform(post(BASE_URL + "/subtract")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(req)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.result").value(6.0))
                    .andExpect(jsonPath("$.operation").value("SUBTRACT"));
        }

        @Test
        @DisplayName("Doit retourner résultat négatif si b > a")
        void subtract_bGreaterThanA_returnsNegativeResult() throws Exception {
            CalculationRequest req = new CalculationRequest(3, 10);
            CalculationResponse res = CalculationResponse.builder()
                    .a(3).b(10).operation("SUBTRACT").result(-7).build();

            when(calculatorService.subtract(3, 10)).thenReturn(res);

            mockMvc.perform(post(BASE_URL + "/subtract")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(req)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.result").value(-7.0));
        }

        @Test
        @DisplayName("Doit appeler calculatorService.subtract une seule fois")
        void subtract_validRequest_callsServiceOnce() throws Exception {
            CalculationRequest req = new CalculationRequest(5, 2);
            CalculationResponse res = CalculationResponse.builder()
                    .a(5).b(2).operation("SUBTRACT").result(3).build();

            when(calculatorService.subtract(5, 2)).thenReturn(res);

            mockMvc.perform(post(BASE_URL + "/subtract")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(req)))
                    .andExpect(status().isOk());

            verify(calculatorService, times(1)).subtract(5, 2);
        }
    }

    // ====================================================================
    //  MULTIPLICATION
    // ====================================================================
    @Nested
    @DisplayName("POST /multiply")
    class MultiplyEndpointTests {

        @Test
        @DisplayName("Doit retourner 200 et le résultat correct")
        void multiply_validRequest_returns200WithResult() throws Exception {
            CalculationRequest req = new CalculationRequest(4, 5);
            CalculationResponse res = CalculationResponse.builder()
                    .a(4).b(5).operation("MULTIPLY").result(20).build();

            when(calculatorService.multiply(4, 5)).thenReturn(res);

            mockMvc.perform(post(BASE_URL + "/multiply")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(req)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.result").value(20.0))
                    .andExpect(jsonPath("$.operation").value("MULTIPLY"));
        }

        @Test
        @DisplayName("Multiplication par zéro retourne résultat zéro")
        void multiply_byZero_returnsZeroResult() throws Exception {
            CalculationRequest req = new CalculationRequest(99, 0);
            CalculationResponse res = CalculationResponse.builder()
                    .a(99).b(0).operation("MULTIPLY").result(0).build();

            when(calculatorService.multiply(99, 0)).thenReturn(res);

            mockMvc.perform(post(BASE_URL + "/multiply")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(req)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.result").value(0.0));
        }

        @Test
        @DisplayName("Doit appeler calculatorService.multiply une seule fois")
        void multiply_validRequest_callsServiceOnce() throws Exception {
            CalculationRequest req = new CalculationRequest(3, 3);
            CalculationResponse res = CalculationResponse.builder()
                    .a(3).b(3).operation("MULTIPLY").result(9).build();

            when(calculatorService.multiply(3, 3)).thenReturn(res);

            mockMvc.perform(post(BASE_URL + "/multiply")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(req)))
                    .andExpect(status().isOk());

            verify(calculatorService, times(1)).multiply(3, 3);
        }
    }

    // ====================================================================
    //  DIVISION
    // ====================================================================
    @Nested
    @DisplayName("POST /divide")
    class DivideEndpointTests {

        @Test
        @DisplayName("Doit retourner 200 et le résultat correct")
        void divide_validRequest_returns200WithResult() throws Exception {
            CalculationRequest req = new CalculationRequest(10, 2);
            CalculationResponse res = CalculationResponse.builder()
                    .a(10).b(2).operation("DIVIDE").result(5).build();

            when(calculatorService.divide(10, 2)).thenReturn(res);

            mockMvc.perform(post(BASE_URL + "/divide")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(req)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.result").value(5.0))
                    .andExpect(jsonPath("$.operation").value("DIVIDE"));
        }

        @Test
        @DisplayName("Division par zéro doit retourner 400 Bad Request")
        void divide_byZero_returns400BadRequest() throws Exception {
            CalculationRequest req = new CalculationRequest(10, 0);

            when(calculatorService.divide(10, 0))
                    .thenThrow(new DivisionByZeroException());

            mockMvc.perform(post(BASE_URL + "/divide")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(req)))
                    .andExpect(status().isBadRequest())
                    .andExpect(jsonPath("$.status").value(400))
                    .andExpect(jsonPath("$.message").exists());
        }

        @Test
        @DisplayName("Division par zéro retourne le bon message d'erreur")
        void divide_byZero_returnsErrorMessage() throws Exception {
            CalculationRequest req = new CalculationRequest(5, 0);

            when(calculatorService.divide(5, 0))
                    .thenThrow(new DivisionByZeroException());

            mockMvc.perform(post(BASE_URL + "/divide")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(req)))
                    .andExpect(status().isBadRequest())
                    .andExpect(jsonPath("$.error").value("Bad Request"));
        }

        @Test
        @DisplayName("Doit appeler calculatorService.divide une seule fois")
        void divide_validRequest_callsServiceOnce() throws Exception {
            CalculationRequest req = new CalculationRequest(8, 4);
            CalculationResponse res = CalculationResponse.builder()
                    .a(8).b(4).operation("DIVIDE").result(2).build();

            when(calculatorService.divide(8, 4)).thenReturn(res);

            mockMvc.perform(post(BASE_URL + "/divide")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(req)))
                    .andExpect(status().isOk());

            verify(calculatorService, times(1)).divide(8, 4);
        }

        @Test
        @DisplayName("Division de zéro par un nombre retourne zéro")
        void divide_zeroByNumber_returnsZero() throws Exception {
            CalculationRequest req = new CalculationRequest(0, 5);
            CalculationResponse res = CalculationResponse.builder()
                    .a(0).b(5).operation("DIVIDE").result(0).build();

            when(calculatorService.divide(0, 5)).thenReturn(res);

            mockMvc.perform(post(BASE_URL + "/divide")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(req)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.result").value(0.0));
        }
    }
}
