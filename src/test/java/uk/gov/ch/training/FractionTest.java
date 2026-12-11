package uk.gov.ch.training;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FractionTest {

    @Test
    void shouldCreateFractionWithNumeratorAndDenominator() {
        Fraction fraction = new Fraction(3, 4);

        assertEquals("3/4", fraction.describe());
    }

    @Test
    void shouldCreateWholeNumberFraction() {
        Fraction fraction = new Fraction(5);

        assertEquals("5/1", fraction.describe());
    }

    @Test
    void shouldCreateDefaultFraction() {
        Fraction fraction = new Fraction();

        assertEquals("1/1", fraction.describe());
    }

    @Test
    void shouldConvertFractionToDouble() {
        Fraction fraction = new Fraction(1, 2);

        assertEquals(0.5, fraction.toDouble());
    }

    @Test
    void shouldAddFractions() {

        Fraction fraction1 = new Fraction(1, 2);
        Fraction fraction2 = new Fraction(1, 4);

        Fraction result = fraction1.add(fraction2);

        assertEquals("6/8", result.describe());
    }

    @Test
    void shouldSubtractFractions() {

        Fraction fraction1 = new Fraction(3, 4);
        Fraction fraction2 = new Fraction(1, 4);

        Fraction result = fraction1.subtract(fraction2);

        assertEquals("8/16", result.describe());
    }

    @Test
    void shouldMultiplyFractions() {

        Fraction result =
                new Fraction(2, 3)
                        .multiply(new Fraction(3, 4));

        assertEquals("6/12", result.describe());
    }

    @Test
    void shouldDivideFractions() {

        Fraction result =
                new Fraction(1, 2)
                        .divide(new Fraction(1, 4));

        assertEquals("4/2", result.describe());
    }
}
