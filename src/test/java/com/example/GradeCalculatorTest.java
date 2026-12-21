package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class GradeCalculatorTest {

    private final GradeCalculator calculator = new GradeCalculator();

    @ParameterizedTest(name = "คะแนน {0} ควรได้เกรด {1}")
    @DisplayName("ทดสอบคะแนนช่วงปกติและค่าขอบ (0-100)")
    @CsvSource({
        "0, F",
        "49, F",
        "50, D",
        "59, D",
        "60, C",
        "69, C",
        "70, B",
        "79, B",
        "80, A",
        "100, A"
    })
    void shouldReturnExpectedGrade(int score, String expectedGrade) {
        assertEquals(expectedGrade, calculator.calculate(score));
    }

    @ParameterizedTest(name = "คะแนน {0} ควร throw IllegalArgumentException")
    @DisplayName("ทดสอบคะแนนนอกช่วง (-1, 101)")
    @ValueSource(ints = {-1, 101})
    void shouldThrowExceptionForInvalidScore(int invalidScore) {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculate(invalidScore);
        });
    }
}