package uk.gov.ch.training;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EasterSundayTest {

    @Test
    void shouldCalculateEasterFor2023() {
        assertArrayEquals(
                new int[]{2023, 4, 9},
                EasterCalculator.calculateEaster(2023));
    }

    @Test
    void shouldCalculateEasterFor2019() {
        assertArrayEquals(
                new int[]{2019, 4, 21},
                EasterCalculator.calculateEaster(2019));
    }

    @Test
    void shouldCalculateEasterFor2017() {
        assertArrayEquals(
                new int[]{2017, 4, 16},
                EasterCalculator.calculateEaster(2017));
    }

    @Test
    void shouldCalculateEasterFor1973() {
        assertArrayEquals(
                new int[]{1973, 4, 22},
                EasterCalculator.calculateEaster(1973));
    }

    @Test
    void shouldCalculateEasterFor1978() {
        assertArrayEquals(
                new int[]{1978, 3, 26},
                EasterCalculator.calculateEaster(1978));
    }

    @Test
    void shouldCalculateEasterFor1789() {
        assertArrayEquals(
                new int[]{1789, 4, 12},
                EasterCalculator.calculateEaster(1789));
    }

    @Test
    void shouldCalculateEasterFor2040() {
        assertArrayEquals(
                new int[]{2040, 4, 1},
                EasterCalculator.calculateEaster(2040));
    }

    @Test
    void shouldCalculateEasterFor1861() {
        assertArrayEquals(
                new int[]{1861, 3, 31},
                EasterCalculator.calculateEaster(1861));
    }

    @Test
    void shouldThrowExceptionWhenYearIsTooLow() {
        assertThrows(
                IllegalArgumentException.class,
                () -> EasterCalculator.calculateEaster(1581));
    }

    @Test
    void shouldThrowExceptionWhenYearIsTooHigh() {
        assertThrows(
                IllegalArgumentException.class,
                () -> EasterCalculator.calculateEaster(3000));
    }

    @Test
    void shouldAcceptLowestValidYear() {
        assertDoesNotThrow(
                () -> EasterCalculator.calculateEaster(1582));
    }

    @Test
    void shouldAcceptHighestValidYear() {
        assertDoesNotThrow(
                () -> EasterCalculator.calculateEaster(2999));
    }
}
