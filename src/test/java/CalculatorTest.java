package src.test.java;

import src.main.java.Calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("CalculatorTest")
class CalculatorTest {

	private final Calculator calculator = new Calculator();

	@Test
	void add() {
	    assertEquals(2, calculator.add(1, 1), "1 + 1 should equal 2");
	}

	@Test
	void mul() {
		assertEquals(4, calculator.mul(2, 2), "2 * 2 should equal 4");
	}

	@Test
	void pow() {
		assertEquals(8, calculator.pow(2, 3), "2 ^ 3 should equal 8");
	}

    @Test
    @DisplayName("Should correctly add two positive numbers")
    void testAdd() {
        double result = calculator.add(2, 3);
        assertEquals(5, result, "2 + 3 should equal 5");
    }

    @Test
    @DisplayName("Should throw an exception when dividing by zero")
    void testDivideByZero() {
        assertThrows(IllegalArgumentException.class, () -> { calculator.div(10, 0); });
    }

}
