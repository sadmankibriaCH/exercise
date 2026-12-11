package uk.gov.ch.training;

public class Fraction {

    private final int numerator;
    private final int denominator;

    public Fraction() {
        this(1, 1);
    }

    public Fraction(int numerator) {
        this(numerator, 1);
    }

    public Fraction(int numerator, int denominator) {
        this.numerator = numerator;
        this.denominator = denominator;
    }

    public String describe() {
        return numerator + "/" + denominator;
    }

    public double toDouble() {
        return (double) numerator / denominator;
    }

    public Fraction add(Fraction other) {

        int newNumerator =
                this.numerator * other.denominator
                        + other.numerator * this.denominator;

        int newDenominator =
                this.denominator * other.denominator;

        return new Fraction(newNumerator, newDenominator);
    }

    public Fraction subtract(Fraction other) {

        int newNumerator =
                this.numerator * other.denominator
                        - other.numerator * this.denominator;

        int newDenominator =
                this.denominator * other.denominator;

        return new Fraction(newNumerator, newDenominator);
    }

    public Fraction multiply(Fraction other) {

        return new Fraction(
                this.numerator * other.numerator,
                this.denominator * other.denominator);
    }

    public Fraction divide(Fraction other) {

        return new Fraction(
                this.numerator * other.denominator,
                this.denominator * other.numerator);
    }
}