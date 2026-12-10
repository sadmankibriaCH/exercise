package uk.gov.ch.training;

import java.util.Scanner;

public class EasterCalculator {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        String again;

        do {
            int year;

            do {
                System.out.print("Enter a year between 1582 and 2999: ");
                year = Integer.parseInt(in.nextLine());

                if (year < 1582 || year > 2999) {
                    System.out.println("Year must be between 1582 and 2999.");
                }

            } while (year < 1582 || year > 2999);

            int a = year % 19;
            int b = year / 100;
            int c = year % 100;
            int d = b / 4;
            int e = b % 4;
            int f = (b + 8) / 25;
            int g = (b - f + 1) / 3;
            int h = (19 * a + b - d - g + 15) % 30;
            int s = c / 4;
            int k = c % 4;
            int q = (32 + 2 * e + 2 * s - h - k) % 7;
            int m = (a + 11 * h + 22 * q) / 451;

            int month = (h + q - 7 * m + 114) / 31;
            int day = ((h + q - 7 * m + 114) % 31) + 1;

            System.out.println("Easter Sunday in " + year
                    + " is on " + day + "/" + month + "/" + year);

            System.out.print("Do you want to calculate another year? (Y/N): ");
            again = in.nextLine();

        } while (again.equalsIgnoreCase("Y"));

        System.out.println("Goodbye!");
        in.close();
    }
}