package com.example.calculator.service;

import com.example.calculator.exception.DivisionByZeroException;
import com.example.calculator.model.CalculationResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

/**
 * Tests unitaires de CalculatorServiceImpl.
 * Aucun contexte Spring chargé → ultra rapide.
 */
class CalculatorServiceImplTest {

    private CalculatorService service;

    @BeforeEach
    void setUp() {
        service = new CalculatorServiceImpl();
    }

    // ====================================================================
    //  ADDITION
    // ====================================================================
    @Nested
    @DisplayName("Addition (a + b)")
    class AdditionTests {

        @Test
        @DisplayName("Addition de deux entiers positifs")
        void add_twoPositiveIntegers_returnsCorrectResult() {
            CalculationResponse response = service.add(3, 5);

            assertThat(response.getResult()).isEqualTo(8.0);
            assertThat(response.getOperation()).isEqualTo("ADD");
            assertThat(response.getA()).isEqualTo(3.0);
            assertThat(response.getB()).isEqualTo(5.0);
        }

        @Test
        @DisplayName("Addition avec un nombre négatif")
        void add_withNegativeNumber_returnsCorrectResult() {
            CalculationResponse response = service.add(-4, 10);

            assertThat(response.getResult()).isEqualTo(6.0);
        }

        @Test
        @DisplayName("Addition de deux nombres négatifs")
        void add_twoNegativeNumbers_returnsNegativeResult() {
            CalculationResponse response = service.add(-3, -7);

            assertThat(response.getResult()).isEqualTo(-10.0);
        }

        @Test
        @DisplayName("Addition avec zéro")
        void add_withZero_returnsSameNumber() {
            CalculationResponse response = service.add(42, 0);

            assertThat(response.getResult()).isEqualTo(42.0);
        }

        @Test
        @DisplayName("Addition de deux zéros")
        void add_zeroAndZero_returnsZero() {
            CalculationResponse response = service.add(0, 0);

            assertThat(response.getResult()).isEqualTo(0.0);
        }

        @Test
        @DisplayName("Addition de décimaux")
        void add_decimals_returnsCorrectResult() {
            CalculationResponse response = service.add(1.5, 2.3);

            assertThat(response.getResult()).isCloseTo(3.8, within(0.0001));
        }

        @Test
        @DisplayName("Addition de grands nombres")
        void add_largeNumbers_returnsCorrectResult() {
            CalculationResponse response = service.add(1_000_000, 2_000_000);

            assertThat(response.getResult()).isEqualTo(3_000_000.0);
        }

        @Test
        @DisplayName("Réponse contient l'opération ADD")
        void add_responseContainsCorrectOperation() {
            CalculationResponse response = service.add(1, 2);

            assertThat(response.getOperation()).isEqualTo("ADD");
        }
    }

    // ====================================================================
    //  SOUSTRACTION
    // ====================================================================
    @Nested
    @DisplayName("Soustraction (a - b)")
    class SubtractionTests {

        @Test
        @DisplayName("Soustraction de deux entiers positifs")
        void subtract_twoPositiveIntegers_returnsCorrectResult() {
            CalculationResponse response = service.subtract(10, 4);

            assertThat(response.getResult()).isEqualTo(6.0);
            assertThat(response.getOperation()).isEqualTo("SUBTRACT");
        }

        @Test
        @DisplayName("Soustraction résultant en nombre négatif")
        void subtract_smallFromLarge_returnsNegativeResult() {
            CalculationResponse response = service.subtract(3, 10);

            assertThat(response.getResult()).isEqualTo(-7.0);
        }

        @Test
        @DisplayName("Soustraction avec nombres négatifs")
        void subtract_withNegativeB_addsAbsoluteValue() {
            CalculationResponse response = service.subtract(5, -3);

            assertThat(response.getResult()).isEqualTo(8.0);
        }

        @Test
        @DisplayName("Soustraction de deux nombres négatifs")
        void subtract_twoNegativeNumbers_returnsCorrectResult() {
            CalculationResponse response = service.subtract(-5, -3);

            assertThat(response.getResult()).isEqualTo(-2.0);
        }

        @Test
        @DisplayName("Soustraction avec zéro en b")
        void subtract_withZeroB_returnsSameNumber() {
            CalculationResponse response = service.subtract(7, 0);

            assertThat(response.getResult()).isEqualTo(7.0);
        }

        @Test
        @DisplayName("Soustraction d'un nombre par lui-même donne zéro")
        void subtract_sameNumbers_returnsZero() {
            CalculationResponse response = service.subtract(99, 99);

            assertThat(response.getResult()).isEqualTo(0.0);
        }

        @Test
        @DisplayName("Soustraction de décimaux")
        void subtract_decimals_returnsCorrectResult() {
            CalculationResponse response = service.subtract(5.5, 2.2);

            assertThat(response.getResult()).isCloseTo(3.3, within(0.0001));
        }

        @Test
        @DisplayName("Réponse contient les bons opérandes")
        void subtract_responseContainsCorrectOperands() {
            CalculationResponse response = service.subtract(8, 3);

            assertThat(response.getA()).isEqualTo(8.0);
            assertThat(response.getB()).isEqualTo(3.0);
        }
    }

    // ====================================================================
    //  MULTIPLICATION
    // ====================================================================
    @Nested
    @DisplayName("Multiplication (a * b)")
    class MultiplicationTests {

        @Test
        @DisplayName("Multiplication de deux entiers positifs")
        void multiply_twoPositiveIntegers_returnsCorrectResult() {
            CalculationResponse response = service.multiply(4, 5);

            assertThat(response.getResult()).isEqualTo(20.0);
            assertThat(response.getOperation()).isEqualTo("MULTIPLY");
        }

        @Test
        @DisplayName("Multiplication par zéro donne zéro")
        void multiply_byZero_returnsZero() {
            CalculationResponse response = service.multiply(999, 0);

            assertThat(response.getResult()).isEqualTo(0.0);
        }

        @Test
        @DisplayName("Multiplication par un donne le même nombre")
        void multiply_byOne_returnsSameNumber() {
            CalculationResponse response = service.multiply(42, 1);

            assertThat(response.getResult()).isEqualTo(42.0);
        }

        @Test
        @DisplayName("Multiplication de deux nombres négatifs donne positif")
        void multiply_twoNegativeNumbers_returnsPositiveResult() {
            CalculationResponse response = service.multiply(-3, -4);

            assertThat(response.getResult()).isEqualTo(12.0);
        }

        @Test
        @DisplayName("Multiplication d'un positif par un négatif donne négatif")
        void multiply_positiveByNegative_returnsNegativeResult() {
            CalculationResponse response = service.multiply(5, -6);

            assertThat(response.getResult()).isEqualTo(-30.0);
        }

        @Test
        @DisplayName("Multiplication de décimaux")
        void multiply_decimals_returnsCorrectResult() {
            CalculationResponse response = service.multiply(2.5, 4.0);

            assertThat(response.getResult()).isEqualTo(10.0);
        }

        @Test
        @DisplayName("Multiplication de grands nombres")
        void multiply_largeNumbers_returnsCorrectResult() {
            CalculationResponse response = service.multiply(1000, 1000);

            assertThat(response.getResult()).isEqualTo(1_000_000.0);
        }

        @Test
        @DisplayName("Réponse contient l'opération MULTIPLY")
        void multiply_responseContainsCorrectOperation() {
            CalculationResponse response = service.multiply(2, 3);

            assertThat(response.getOperation()).isEqualTo("MULTIPLY");
        }
    }

    // ====================================================================
    //  DIVISION
    // ====================================================================
    @Nested
    @DisplayName("Division (a / b)")
    class DivisionTests {

        @Test
        @DisplayName("Division entière exacte")
        void divide_exactDivision_returnsCorrectResult() {
            CalculationResponse response = service.divide(10, 2);

            assertThat(response.getResult()).isEqualTo(5.0);
            assertThat(response.getOperation()).isEqualTo("DIVIDE");
        }

        @Test
        @DisplayName("Division avec résultat décimal")
        void divide_withDecimalResult_returnsCorrectResult() {
            CalculationResponse response = service.divide(10, 3);

            assertThat(response.getResult()).isCloseTo(3.333, within(0.001));
        }

        @Test
        @DisplayName("Division par un donne le même nombre")
        void divide_byOne_returnsSameNumber() {
            CalculationResponse response = service.divide(25, 1);

            assertThat(response.getResult()).isEqualTo(25.0);
        }

        @Test
        @DisplayName("Division de zéro par un nombre donne zéro")
        void divide_zeroByNumber_returnsZero() {
            CalculationResponse response = service.divide(0, 5);

            assertThat(response.getResult()).isEqualTo(0.0);
        }

        @Test
        @DisplayName("Division de deux nombres négatifs donne positif")
        void divide_twoNegativeNumbers_returnsPositiveResult() {
            CalculationResponse response = service.divide(-10, -2);

            assertThat(response.getResult()).isEqualTo(5.0);
        }

        @Test
        @DisplayName("Division d'un positif par un négatif donne négatif")
        void divide_positiveByNegative_returnsNegativeResult() {
            CalculationResponse response = service.divide(10, -2);

            assertThat(response.getResult()).isEqualTo(-5.0);
        }

        @Test
        @DisplayName("Division par zéro lève DivisionByZeroException")
        void divide_byZero_throwsDivisionByZeroException() {
            assertThatThrownBy(() -> service.divide(10, 0))
                    .isInstanceOf(DivisionByZeroException.class)
                    .hasMessageContaining("zéro");
        }

        @Test
        @DisplayName("Division de zéro par zéro lève DivisionByZeroException")
        void divide_zeroByZero_throwsDivisionByZeroException() {
            assertThatThrownBy(() -> service.divide(0, 0))
                    .isInstanceOf(DivisionByZeroException.class);
        }

        @Test
        @DisplayName("Division de décimaux")
        void divide_decimals_returnsCorrectResult() {
            CalculationResponse response = service.divide(7.5, 2.5);

            assertThat(response.getResult()).isEqualTo(3.0);
        }

        @Test
        @DisplayName("Réponse contient les bons opérandes")
        void divide_responseContainsCorrectOperands() {
            CalculationResponse response = service.divide(9, 3);

            assertThat(response.getA()).isEqualTo(9.0);
            assertThat(response.getB()).isEqualTo(3.0);
            assertThat(response.getOperation()).isEqualTo("DIVIDE");
        }
    }
}
