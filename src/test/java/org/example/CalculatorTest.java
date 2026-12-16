package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {

	Calculator calculator = new Calculator();

	@Test
	void testAddition() {
		assertEquals(30, calculator.add(10, 20));
	}

	@Test
	void testSubtraction() {
		assertEquals(-10, calculator.sub(10, 20));
	}

	@Test
	void testMultiplication() {
		assertEquals(10, calculator.mul(5, 2));
	}

	@Test
	void testDivision() {
		assertEquals(2, calculator.div(10, 5));
	}

	@Test
	void testDivisionByZero() {
		assertThrows(
				ArithmeticException.class,
				() -> calculator.div(10, 0)
		);
	}
}