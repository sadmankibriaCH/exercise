package uk.gov.ch.training;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CompanyClassifierTest {

    @Test
    void shouldClassifyMicroCompany() {
        assertEquals(
                CompanySize.MICRO,
                CompanyClassifier.classify(
                        900_000,
                        400_000,
                        8));
    }

    @Test
    void shouldClassifySmallCompany() {
        assertEquals(
                CompanySize.SMALL,
                CompanyClassifier.classify(
                        10_000_000,
                        5_000_000,
                        100));
    }

    @Test
    void shouldClassifyMediumCompany() {
        assertEquals(
                CompanySize.MEDIUM,
                CompanyClassifier.classify(
                        40_000_000,
                        20_000_000,
                        200));
    }

    @Test
    void shouldClassifyLargeCompany() {
        assertEquals(
                CompanySize.LARGE,
                CompanyClassifier.classify(
                        100_000_000,
                        50_000_000,
                        500));
    }

    @Test
    void shouldStillBeMicroWhenOnlyTwoConditionsAreMet() {
        assertEquals(
                CompanySize.MICRO,
                CompanyClassifier.classify(
                        900_000,
                        400_000,
                        100));
    }

    @Test
    void shouldStillBeSmallWhenOnlyTwoConditionsAreMet() {
        assertEquals(
                CompanySize.SMALL,
                CompanyClassifier.classify(
                        10_000_000,
                        5_000_000,
                        200));
    }

    @Test
    void shouldStillBeMediumWhenOnlyTwoConditionsAreMet() {
        assertEquals(
                CompanySize.MEDIUM,
                CompanyClassifier.classify(
                        50_000_000,
                        20_000_000,
                        500));
    }
}
