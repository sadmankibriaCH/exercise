package uk.gov.ch.training;

public class CompanyClassifier {

    public static CompanySize classify(double turnover,
                                       double balanceSheetTotal,
                                       int employees) {

        int microConditions = 0;

        if (turnover <= 1_000_000) {
            microConditions++;
        }

        if (balanceSheetTotal <= 500_000) {
            microConditions++;
        }

        if (employees <= 10) {
            microConditions++;
        }

        if (microConditions >= 2) {
            return CompanySize.MICRO;
        }

        int smallConditions = 0;

        if (turnover <= 15_000_000) {
            smallConditions++;
        }

        if (balanceSheetTotal <= 7_500_000) {
            smallConditions++;
        }

        if (employees <= 50) {
            smallConditions++;
        }

        if (smallConditions >= 2) {
            return CompanySize.SMALL;
        }

        int mediumConditions = 0;

        if (turnover <= 54_000_000) {
            mediumConditions++;
        }

        if (balanceSheetTotal <= 27_000_000) {
            mediumConditions++;
        }

        if (employees <= 250) {
            mediumConditions++;
        }

        if (mediumConditions >= 2) {
            return CompanySize.MEDIUM;
        }

        return CompanySize.LARGE;
    }
}
